package co.com.flexiespumas.erp.responses.profiles;

import co.com.flexiespumas.erp.entities.profiles.ProfileAccess;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileAccessResponse {
    private Long profileAcessId;
    private String roleName;

    public ProfileAccessResponse(ProfileAccess profileAccess) {
        this.profileAcessId = profileAccess.getId();
        this.roleName = profileAccess.getRole().getName();

    }
}
