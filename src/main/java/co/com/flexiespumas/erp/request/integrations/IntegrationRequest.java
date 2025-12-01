package co.com.flexiespumas.erp.request.integrations;

import java.util.List;

import co.com.flexiespumas.erp.annotations.ValidIntegrationRequest;
import co.com.flexiespumas.erp.objects.utils.PhoneMask;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@ValidIntegrationRequest
public class IntegrationRequest {

    @NotBlank(message = "The name cannot be null or empty")
    @Size(min = 1, max = 100, message = "The name must be between 1 and 100 characters")
    private String name;

    private Long platformId;

    @NotNull(message = "The registerType cannot be null")
    private Long registerTypeId;

    private Boolean isExternal;
    
    private Long responsibleId;
    
    private Long notificationsProfileId;

    @Size(max = 100, message = "The namesExternal must be less than 255 characters")
    private String externalNames;

    @Size(max = 100, message = "The surnamesExternal must be less than 255 characters")
    private String externalSurnames;

    private PhoneMask externalPhone;

    @Size(max = 255, message = "The phone must be less than 255 characters")
    private String externalEmail;

    private String username;

    private String password;
    
    private String endpointLogIn;

    private String endpoint;

    @NotNull(message = "active cannot be null")
    private Boolean active;

    private List<List<Long>> geographyOrgEntitiesIds;
    
    private List<List<Long>> organizativeOrgEntitiesIds;

    private List<Long> stores;

    private List<Long> workPositionCategories;
    
    private List<Long> workPositions;

    private List<Long> selectedProfileColumns;
}