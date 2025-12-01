package co.com.flexiespumas.erp.responses.integrations;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegrationForListResponse {

    private Long id;

    private String name;
    
    private PlatformResponse platform;

    private RegisterTypesResponse registerType;

    private Long count;

    private String responsibleNames;

    private String responsibleEmail;

    private String responsiblePhone;

    private Boolean isActive;
}