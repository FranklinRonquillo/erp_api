package co.com.flexiespumas.erp.responses.integrations;

import java.time.format.DateTimeFormatter;

import co.com.flexiespumas.erp.entities.integrations.IntegrationProfilesSolicitude;
import co.com.flexiespumas.erp.enums.utils.DateFormatEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegProfSolicitudeResponse {
    private Long id;
    
    private String solicitudeDate;

    public IntegProfSolicitudeResponse(IntegrationProfilesSolicitude integrationProfilesSolicitude) {
        this.id = integrationProfilesSolicitude.getId();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateFormatEnum.YYYY_MM_DD_HH_MM_A.getValue());
        this.solicitudeDate = integrationProfilesSolicitude.getSolicitudeDate().format(formatter);
    }
}