package co.com.flexiespumas.erp.services.profiles;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileAccess;
import co.com.flexiespumas.erp.enums.utils.RoleEnum;
import co.com.flexiespumas.erp.repositories.profiles.ProfileAccessRepository;
import co.com.flexiespumas.erp.services.user.RoleService;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ProfileAccessService {

    private final ProfileAccessRepository profileAccessRepository;

    private final RoleService roleService;

    @Transactional
    public ProfileAccess createProfileAccess(Profile profile, Long roleId) {
        ProfileAccess profileAccess = new ProfileAccess();
        profileAccess.setProfile(profile);
        profileAccess.setRole(roleService.findByIdAndRoleStatusId(roleId));
        profileAccessRepository.save(profileAccess);
        if (roleId.equals(RoleEnum.SUPERADMIN.getRoleId())) {
            profile.getUser().setSuperadmin(true);
            profileAccessRepository.updateSuperAdmin(profile);
        }
        return profileAccess;
    }

    @Transactional
    public ProfileAccess updateProfileAccess(Profile profile, Long roleId) {
        Optional<ProfileAccess> optional = profileAccessRepository.findByProfileAndAudienceIsNull(profile);
        if (optional.isEmpty()) {
            return this.createProfileAccess(profile, roleId);
        } else if (!optional.get().getRole().getId().equals(roleId)) {
            optional.get().setRole(roleService.findByIdAndRoleStatusId(roleId));
            if (roleId.equals(RoleEnum.SUPERADMIN.getRoleId())) {
                profile.getUser().setSuperadmin(true);
                profileAccessRepository.updateSuperAdmin(profile);
            }else {
                profile.getUser().setSuperadmin(false);
            }
            profileAccessRepository.save(optional.get());
        }
        return optional.get();
    }

    public boolean validateProfileAccess(Profile profile, Long roleId) {
        return profileAccessRepository.validProfileAccess(profile, roleId);
    }

    public Optional<ProfileAccess> findProfileAccessByProfile(Profile profile) {
        return profileAccessRepository.findByProfileAndAudienceIsNull(profile);
    }
}
