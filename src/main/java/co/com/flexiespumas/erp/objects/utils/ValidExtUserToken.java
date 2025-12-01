package co.com.flexiespumas.erp.objects.utils;

import co.com.flexiespumas.erp.entities.user.ExternalUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidExtUserToken {
    private ExternalUser user;
    private String token;
}
