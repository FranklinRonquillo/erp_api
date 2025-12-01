package co.com.flexiespumas.erp.objects.utils;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.settings.Setting;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserTypeEnum;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.Data;

@Data
public class BasicTokenInfo {
    private Long userId;
    private Long profileId;
    private String email;
    private String usernameCode;
    private String fullName;
    private Boolean acceptedTerms;
    private Boolean finishedLocalization;
    private String storeInfo;
    private Long roleId;
    private boolean mobileAccess;
    private Long userTypeId;

    // @Hidden
    // private String token;
    @Hidden
    private String password;

    public BasicTokenInfo(Users user, Profile profile, Long roleId, boolean mobileAccess) {
        this.userId = user.getId();
        this.profileId = profile.getId();
        this.email = user.getEmail();
        this.usernameCode = user.getUsernameCode();
        this.fullName = profile.getFullName();
        this.validFillSettings(user.getSettings());
        this.storeInfo = profile.getStoreCode() + " - " + profile.getStoreDenomination();
        this.roleId = roleId;
        this.mobileAccess = mobileAccess;
        this.userTypeId = MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId();
        this.password = user.getPassword();
    }

    private void validFillSettings(Setting setting) {
        if (setting != null) {
            this.acceptedTerms = setting.getAcceptedTerms();
            this.finishedLocalization = (setting.getCountry() != null && setting.getTimeFormat() != null);
        }
    }

    public BasicTokenInfo(MasterUser masterUser, Long roleId, boolean mobileAccess) {
        this.userId = masterUser.getId();
        this.email = masterUser.getEmail();
        this.usernameCode = masterUser.getUsernameCode();
        this.fullName = masterUser.getName();
        this.validFillSettings(masterUser.getSettings());
        this.roleId = roleId;
        this.mobileAccess = mobileAccess;
        this.userTypeId = masterUser.getMasterUserType().getId();
        this.password = masterUser.getPassword();
    }
}
