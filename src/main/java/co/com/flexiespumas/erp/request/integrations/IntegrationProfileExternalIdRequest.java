package co.com.flexiespumas.erp.request.integrations;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class IntegrationProfileExternalIdRequest {
    
    @NotBlank(message = "The externalId is required")
    @Size(max = 100, message = "The externalId cannot be longer than 100 characters")
    private String externalId;
    
    @Size(max = 100, message = "The optionalExternalId cannot be longer than 100 characters")
    private String optionalExternalId;
}