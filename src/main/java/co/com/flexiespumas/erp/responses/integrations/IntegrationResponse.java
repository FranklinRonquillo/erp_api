package co.com.flexiespumas.erp.responses.integrations;

import java.util.Map;

import co.com.flexiespumas.erp.entities.integrations.Integration;
import co.com.flexiespumas.erp.objects.utils.PhoneMask;
import co.com.flexiespumas.erp.services.utils.EncryptionUtilService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegrationResponse {

    private Long id;

    private String name;

    private PlatformResponse platform;

    private RegisterTypesResponse registerType;

    private Boolean isExternal;

    private ProfileForIntegrationsResponse responsible;
    
    private ProfileForIntegrationsResponse notificationsProfile;

    private String externalNames;

    private String externalSurnames;

    private PhoneMask externalPhone;

    private String externalPhoneList;

    private String externalEmail;

    private Long count;

    private String username;
    
    private String password;

    private String endpointLogIn;

    private String endpoint;

    private Boolean isActive;

    private Map<String, Object> entities;
 
    public IntegrationResponse(Integration integration) {
        this.id = integration.getId();
        this.name = integration.getName();

        this.platform = integration.getPlatform() == null ? null : new PlatformResponse(integration.getPlatform());
        this.registerType = new RegisterTypesResponse(integration.getIntegrationRegisterType());

        if (integration.getResponsible() != null) {
            this.responsible = new ProfileForIntegrationsResponse(integration.getResponsible());
        }
        
        if (integration.getNotificationsProfile() != null) {
            this.notificationsProfile = new ProfileForIntegrationsResponse(integration.getNotificationsProfile());
        }

        this.externalNames = integration.getExternalNames();
        this.externalSurnames = integration.getExternalSurnames();
        this.externalPhone = integration.getExternalPhone();
        this.externalEmail = integration.getExternalEmail();
        this.username = integration.getUsername();
        this.password = integration.getPassword() == null ? null : EncryptionUtilService.decrypt(integration.getPassword());
        this.endpointLogIn = integration.getEndpointLogIn();
        this.endpoint = integration.getEndpoint();
        this.isExternal = integration.getIsExternal();
        this.entities = integration.getEntitiesIds();
        this.isActive = integration.getAudit().getIsActive();
    }

    public IntegrationResponse(Object[] integration) {
        this.id = (Long) integration[0];
        this.name = (String) integration[1];

        RegisterTypesResponse rg = new RegisterTypesResponse();
        rg.setId((Long) integration[2]);
        rg.setName((String) integration[3]);
        this.registerType = rg;

        this.count = (Long) integration[4];

        this.externalNames = integration[5] == null ? "" : (String) integration[5];
        this.externalEmail = integration[6] == null ? "" : (String) integration[6];
        this.externalPhoneList = integration[7] == null ? "" : (String) integration[7];
        this.isActive = (Boolean) integration[8];
    }
    
    public IntegrationResponse(Integration integration, Long count) {
        this(integration);
        this.count = count == null ? 0 : count;
    }
}