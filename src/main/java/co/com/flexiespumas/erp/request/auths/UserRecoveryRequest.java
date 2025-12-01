package co.com.flexiespumas.erp.request.auths;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRecoveryRequest {
    private String imei;
    private boolean app;
    private String email;
    private Long userTypeId;
}
