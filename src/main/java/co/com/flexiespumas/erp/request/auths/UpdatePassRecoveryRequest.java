package co.com.flexiespumas.erp.request.auths;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePassRecoveryRequest {
    @NotBlank(message = "The email or ID is required")
    private String email;
    private String imei;
    @NotBlank(message = "The password is required")
    private String password;
    @NotBlank(message = "The confirmPassword is required")
    private String confirmPassword;
    private boolean app;
    private Long userTypeId;
}
