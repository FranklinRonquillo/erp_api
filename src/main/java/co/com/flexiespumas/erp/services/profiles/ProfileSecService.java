package co.com.flexiespumas.erp.services.profiles;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileAccess;
import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.objects.utils.ModPermAuthObject;
import co.com.flexiespumas.erp.repositories.profiles.ProfileRepository;
import co.com.flexiespumas.erp.services.user.PermissionService;
import co.com.flexiespumas.erp.services.utils.UtilStaticService;
import co.com.flexiespumas.erp.services.utils.coreorganizations.CoreOrganizationService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileSecService {

    private final ProfileRepository profileRepository;

    private final PermissionService permissionService;
    private final CoreOrganizationService coreOrganizationService;

    @Async
    public void updateAuthObjects(List<ProfileAccess> profileAccesses) {
        for (ProfileAccess profileAccess : profileAccesses) {
            Profile profile = profileAccess.getProfile();
            List<ModPermAuthObject> permissions = permissionService.findPermissionRoleByProfile(profile)
                    .stream()
                    .map(ModPermAuthObject::new)
                    .toList();
            profile.setAuthorizationObject(new AuthorizationObject(permissions));
            profileRepository.save(profile);
            coreOrganizationService.updateAuthorizationObject(profile);
        }
    }

    public List<Profile> findByAudience(Audience audience) {
        return profileRepository.findByAudience(
                UtilStaticService.convertListToString(audience.getEstGeoIds()),
                UtilStaticService.convertListToString(audience.getEstOrgIds()),
                audience.getStoreId(),
                audience.getWorkPositionCategoryId(),
                audience.getGroupId(),
                audience.getProfileId(),
                audience.getApprovalManager());
    }
}
