package co.com.flexiespumas.erp.request.auths;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePassRecoveryRequest {
    @NotBlank(message = "The email or ID is required")
    private String email;
    private String imei;
    private boolean app;
    private String accessCode;
    private Long userTypeId;
}
