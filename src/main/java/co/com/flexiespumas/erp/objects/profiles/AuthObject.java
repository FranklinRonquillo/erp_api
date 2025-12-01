package co.com.flexiespumas.erp.objects.profiles;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AuthObject {
    private ProfAuthObj authorizationObject;

    public AuthObject(Profile profile) {
        this.authorizationObject = new ProfAuthObj(profile);
    }
}
