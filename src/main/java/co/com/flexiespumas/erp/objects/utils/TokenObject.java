package co.com.flexiespumas.erp.objects.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TokenObject {
    private Long masterProfileId;
    private Long userId;
    private boolean app;
    private String token;
    private Long userTypeId;

    public TokenObject(BasicTokenInfo basicTokenInfo, String token) {
        this.masterProfileId = basicTokenInfo.getProfileId();
        this.userId = basicTokenInfo.getUserId();
        this.app = basicTokenInfo.isMobileAccess();
        this.token = token;
        this.userTypeId = basicTokenInfo.getUserTypeId();
    }
}
