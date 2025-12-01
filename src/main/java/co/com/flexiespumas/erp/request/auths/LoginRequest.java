package co.com.flexiespumas.erp.request.auths;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
    @NotBlank(message = "The email or ID is required")
    private String email;
    @NotBlank(message = "The password is required")
    private String password;
    private boolean app;
    private String imei;
    private Long userTypeId;
    private DeviceInfoRequest deviceInfo;
}

