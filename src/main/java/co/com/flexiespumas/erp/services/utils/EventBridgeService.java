package co.com.flexiespumas.erp.services.utils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.enums.events.SourceEventEnum;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.services.utils.events.AwsEventBridgeConfig;
import co.com.flexiespumas.erp.services.utils.events.JsonUtil;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.eventbridge.EventBridgeClient;
import software.amazon.awssdk.services.eventbridge.model.PutEventsRequest;
import software.amazon.awssdk.services.eventbridge.model.PutEventsRequestEntry;
import software.amazon.awssdk.services.eventbridge.model.PutEventsResponse;

import java.io.IOException;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventBridgeService {

    private final AwsEventBridgeConfig awsEventBridgeConfig;

    private EventBridgeClient createEventBridge() {
        return EventBridgeClient.builder()
                .credentialsProvider(awsEventBridgeConfig.getCredential())
                .region(Region.of(awsEventBridgeConfig.getRegion()))
                .build();
    }

    private PutEventsRequestEntry buildRequestEntry(String stringMarshall, String typeEvent) throws IOException {
        try {
            return PutEventsRequestEntry.builder()
                    .time(Instant.now())
                    .source(SourceEventEnum.SOURCE_USERS.getSource())
                    .detailType(typeEvent)
                    .eventBusName(awsEventBridgeConfig.getEventBus())
                    .detail(stringMarshall)
                    .build();
        }catch (Exception e ){
            log.error("Error building event request entry: {}", e.getMessage(), e);
            throw new BadRequestException(ExceptionCodeEnum.N01AWSS02);
        }
    }

    public void publishEvent(Object stringMarshall, String typeEvent){
        try {
            String event = JsonUtil.marshall(stringMarshall);
            String eventDetail = String.format("{\"data\": %s}", event);
            sendEvent(eventDetail, typeEvent);
        } catch (IOException e) {
            log.error("Error marshalling Event: {}", e.getMessage(), e);
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }
    public void publishEventAuthId(Object stringMarshall, String typeEvent, long id){
        try {
            String event = JsonUtil.marshall(stringMarshall);
            String eventDetail = String.format("{\"id\": %s, \"data\": %s}", id, event);
            sendEvent(eventDetail, typeEvent);
        } catch (IOException e) {
            log.error("Error marshalling Event: {}", e.getMessage(), e);
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }
    public void publishEventAuth(Object stringMarshall, String typeEvent, String token){
        try {
            String event = JsonUtil.marshall(stringMarshall);
            String eventDetail = String.format("{\"authorization\": \"%s\", \"data\": %s}", token, event);
            sendEvent(eventDetail, typeEvent);
        } catch (IOException e) {
            log.error("Error marshalling Event Auth: {}", e.getMessage(), e);
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }
    public void publishEventAuthId(Object stringMarshall, String typeEvent, String token, long id){
        try {
            String event = JsonUtil.marshall(stringMarshall);
            String eventDetail = String.format("{\"authorization\": \"%s\",\"id\": %s, \"data\": %s}", token, id, event);
            sendEvent(eventDetail, typeEvent);
        } catch (IOException e) {
            log.error("Error marshalling Event Id: {}", e.getMessage(), e);
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }

    private void sendEvent(String eventDetail, String typeEvent) throws IOException {
        try (EventBridgeClient eventBridge = createEventBridge()) {
            PutEventsRequest request = PutEventsRequest.builder()
                    .entries(buildRequestEntry(eventDetail, typeEvent))
                    .build();
            PutEventsResponse resultPutEvent = eventBridge.putEvents(request);
            if (resultPutEvent.failedEntryCount() > 0) {
                log.error("Error sending TypeEvent: {} eventError: {}", typeEvent,
                        resultPutEvent.entries().getFirst().errorMessage());
            } else {
                log.info("Event sent successfully. TypeEvent: {} with EventId: {}", typeEvent,
                        resultPutEvent.entries().getFirst().eventId());
            }
        } catch (Exception e) {
            log.error("Error while sending TypeEvent: {} eventError: {}",  typeEvent, e.getMessage(), e);
            throw new BadRequestException(ExceptionCodeEnum.N01AWSS02);
        }
    }

}
