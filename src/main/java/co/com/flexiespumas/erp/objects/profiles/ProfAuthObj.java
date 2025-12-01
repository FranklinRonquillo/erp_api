package co.com.flexiespumas.erp.objects.profiles;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.objects.utils.ModPermAuthObject;

@Data
@NoArgsConstructor
public class ProfAuthObj {
    private boolean superadmin;
    private List<ModPermAuthObject> modules;

    public ProfAuthObj(Profile profile) {
        this.superadmin = profile.getUser().isSuperadmin();
        this.modules = (profile.getAuthorizationObject() != null ? profile.getAuthorizationObject().getModules() : new ArrayList<>());
    }

    public ProfAuthObj(MasterUser masterUser) {
        this.superadmin = masterUser.isSuperadmin();
        this.modules = (masterUser.getAuthorizationObject() != null ? masterUser.getAuthorizationObject().getModules() : new ArrayList<>());
    }
}
