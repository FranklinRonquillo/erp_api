package co.com.flexiespumas.erp.request.integrations;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManyProfilesInIntegrationRequest {

    @NotNull(message = "The profiles cannot be null")
    private List<Long> profiles;

    @NotNull(message = "The integrationId cannot be null")
    private Long integrationId;
}