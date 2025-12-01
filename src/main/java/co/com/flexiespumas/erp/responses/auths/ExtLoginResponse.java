package co.com.flexiespumas.erp.responses.auths;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExtLoginResponse {
    private String token;
    private String user;
    private String usernameCode;
    private Long tokenExpires;
    private String refreshToken;
    private Long refreshTokenExpires;
}
