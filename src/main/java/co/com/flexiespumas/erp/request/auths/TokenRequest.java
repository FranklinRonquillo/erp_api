package co.com.flexiespumas.erp.request.auths;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenRequest {
    private String email;
    private String role;
}
