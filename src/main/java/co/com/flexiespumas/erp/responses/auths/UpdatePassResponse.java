package co.com.flexiespumas.erp.responses.auths;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePassResponse {
    private LoginResponse loginData;
    private String codeGranted;
}
