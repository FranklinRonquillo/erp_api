package co.com.flexiespumas.erp.services.utils.events;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JsonUtil {
    public static String marshall(Object object) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("Ocurrió un error al procesar el objeto: {}", e.getMessage());
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }
}
