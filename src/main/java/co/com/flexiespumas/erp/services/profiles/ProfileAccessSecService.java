package co.com.flexiespumas.erp.services.profiles;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileAccess;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.repositories.profiles.ProfileAccessRepository;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.responses.utils.AudienceDetailResponse;
import co.com.flexiespumas.erp.services.utils.UtilStaticService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProfileAccessSecService {

    private final ProfileAccessRepository profileAccessRepository;
    private final ProfileSecService profileSecService;
//    private final UtilService utilService;

    public void createProfileAccess(List<Audience> audiences, Role role){
        Set<Long> processedProfileIds = new HashSet<>();
        List<ProfileAccess> allAssignments = new ArrayList<>();

        for (Audience audience : audiences) {
            List<Profile> profiles = profileSecService.findByAudience(audience);
            for (Profile profile : profiles) {
                if (processedProfileIds.add(profile.getId())) {
                    allAssignments.add(new ProfileAccess(profile, role, audience));
                }
            }
        }

        if (!allAssignments.isEmpty()) {
            profileAccessRepository.saveAll(allAssignments);
            profileSecService.updateAuthObjects(allAssignments);
        }
    }

    public Page<AudienceDetailResponse> finByRoleAndAudience(Audience audience, FilterRequest filterRequest) {
        if(filterRequest.getColumn()!=null) {
            filterRequest.setColumn(this.replaceColumnNameForAssignmentOrderTable(filterRequest.getColumn()));
        }
        Pageable pageable = UtilStaticService.createPageAndSort(filterRequest);
        return profileAccessRepository.findByAudience(audience.getId(), pageable)
                .map(AudienceDetailResponse::new);
    }

    public String replaceColumnNameForAssignmentOrderTable(String request) {
        return switch (request) {
            case "usernameCode" -> "usernameCode";
            case "profileFullName" -> "fullName";
            case "workPositionCategoryDenomination" -> "workPositionCategoryDenomination";
            case "departmentName" -> "departmentName";
            case "storeDenomination" -> "storeDenomination";
            default -> "id";
        };
    }
}
