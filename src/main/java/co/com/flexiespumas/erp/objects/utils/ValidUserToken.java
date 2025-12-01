package co.com.flexiespumas.erp.objects.utils;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.user.Users;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidUserToken {
    private Users user;
    private String token;
    private boolean mobile;
    private Long userTypeId;
    private MasterUser masterUser;
    private boolean superAdmin;
    private AuthorizationObject authorizationObject;

    public ValidUserToken(Long userTypeId, String token) {
        this.token = token;
        this.userTypeId = userTypeId;
    }
}
