package co.com.flexiespumas.erp.responses.integrations;

import co.com.flexiespumas.erp.entities.integrations.IntegrationProfile;
import co.com.flexiespumas.erp.entities.integrations.IntegrationProfileStatus;
import co.com.flexiespumas.erp.responses.profiles.ProfileResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegrationProfileResponse {

    private Long id;
    
    private ProfileResponse profile;

    private IntegrationResponse platform;
    
    private String externalId;

    private String optionalExternalId;
    
    private IntegrationProfileStatus status;

    public IntegrationProfileResponse(IntegrationProfile integrationProfile) {
        this.id = integrationProfile.getId();
        this.profile = new ProfileResponse(integrationProfile.getProfile());
        this.platform = new IntegrationResponse(integrationProfile.getIntegration());
        this.externalId = integrationProfile.getExternalId();
        this.optionalExternalId = integrationProfile.getOptionalExternalId();
        this.status = integrationProfile.getStatus();
    }
    
    public IntegrationProfileResponse(IntegrationProfile integrationProfile, ProfileResponse profileResponse) {
        this.id = integrationProfile.getId();
        this.profile = profileResponse;
        this.platform = new IntegrationResponse(integrationProfile.getIntegration());
        this.externalId = integrationProfile.getExternalId();
        this.optionalExternalId = integrationProfile.getOptionalExternalId();
        this.status = integrationProfile.getStatus();
    }
}