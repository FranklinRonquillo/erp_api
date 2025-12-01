package co.com.flexiespumas.erp.responses.integrations;

import co.com.flexiespumas.erp.entities.integrations.IntegrationProfileStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileIntegrationFilterListResponse {

    private Long id;
    
    private ProfileDetailForIntegrationResponse profile;
    
    private String externalId;
    
    private String optionalExternalId;
    
    private IntegrationProfileStatus status;

    private String errors;
}