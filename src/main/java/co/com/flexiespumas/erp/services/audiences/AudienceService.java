package co.com.flexiespumas.erp.services.audiences;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.repositories.audiences.AudienceRepository;
import co.com.flexiespumas.erp.request.utils.AudienceRequest;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.responses.utils.AudienceResponse;
import co.com.flexiespumas.erp.responses.utils.RoleAudienceResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.profiles.ProfileAccessSecService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AudienceService {
    /*
     * Repositories
     * */
    private final AudienceRepository audienceRepository;
//    private final UtilService utilService;
    private final ProfileAccessSecService profileAccessSecService;

    /*
     * Services
     * */

    @Transactional
    public void deleteGeoAudiencesByRole(Role role) {
        this.audienceRepository.deleteByRole(role);
    }

    @Transactional
    public List<Audience> createOrUpdateSolAudiencesByRole(Role role, List<AudienceRequest> audienceRequests) {
        this.deleteGeoAudiencesByRole(role);
        List<Audience> audiences = new ArrayList<>();
        if (!audienceRequests.isEmpty()) {
            this.validCreationForSolAudiences(audiences, role, audienceRequests);
        }
        return audiences;
    }

    @Transactional
    public void validCreationForSolAudiences(List<Audience> audiences, Role role, List<AudienceRequest> audienceRequest) {
        audienceRequest.forEach(request -> {
            this.validConfigAudience(request, (long) audienceRequest.indexOf(request));
            this.validAudienceReqIsEmpty(request, (long) audienceRequest.indexOf(request));
            audiences.add(this.createAudienceByRole(role, request));
        });
    }

    public void validConfigAudience(AudienceRequest request, Long index) {
        if (this.checkConfigAudience(request)) {
            throw new BadRequestException(ExceptionCodeEnum.C01AUD02, index);
        }
    }

    public void validAudienceReqIsEmpty(AudienceRequest request, Long index) {
        if (this.checkAudienceReqIsEmpty(request)) {
            throw new BadRequestException(ExceptionCodeEnum.C01AUD01, index);
        }
    }

    @Transactional
    public Audience createAudienceByRole(Role role, AudienceRequest audienceRequest) {
        Audience audience = new Audience();
        audience.setRole(role);
        this.validGeoStructureIsEmpty(audience, audienceRequest.getEstGeoIds());
        this.validOrgStructureIsEmpty(audience, audienceRequest.getEstOrgIds());
        audience.setStoreId(audienceRequest.getStoreId());
        audience.setWorkPositionCategoryId(audienceRequest.getWorkPosCatId());
        audience.setGroupId(audienceRequest.getGroupId());
        audience.setApprovalManager(audienceRequest.getApprovalManager());
        audience.setProfileId(audienceRequest.getProfileId());
        return this.audienceRepository.save(audience);
    }

    public void validGeoStructureIsEmpty(Audience audience, List<Long> estGeoIds) {
        if (!isListEmpty(estGeoIds)) {
            audience.setEstGeoIds(estGeoIds);
        }
    }

    public void validOrgStructureIsEmpty(Audience audience, List<Long> estOrgIds) {
        if (!isListEmpty(estOrgIds)) {
            audience.setEstOrgIds(estOrgIds);
        }
    }


    public boolean checkConfigAudience(AudienceRequest req) {
        return req.getGroupId() != null &&
                (req.getStoreId() != null ||
                        req.getWorkPosCatId() != null ||
                        !this.isListEmpty(req.getEstGeoIds()) ||
                        !this.isListEmpty(req.getEstOrgIds()));
    }

    public boolean checkAudienceReqIsEmpty(AudienceRequest req) {
        return this.isListEmpty(req.getEstGeoIds())
                && this.isListEmpty(req.getEstOrgIds()) && req.getStoreId() == null
                && req.getWorkPosCatId() == null && req.getGroupId() == null
                && req.getApprovalManager() == null && req.getProfileId() == null;
    }


    public <T> boolean isListEmpty(List<T> list) {
        return list == null || list.isEmpty();
    }

    public Audience findAudienceByIdAndRole(Long audienceId, Role role) {
        return UtilService.checkOptionalEmpty(audienceRepository.findByRoleAndId(role, audienceId), ExceptionCodeEnum.C01AUD03);
    }

    public RoleAudienceResponse finAudienceDetailByRoleAndAudience(Role role, Long audienceId, FilterRequest filterRequest) {
        RoleAudienceResponse response = new RoleAudienceResponse();
        Audience audience = this.findAudienceByIdAndRole(audienceId, role);
        response.setAudienceResponse(new AudienceResponse(audience));
        response.setData(profileAccessSecService.finByRoleAndAudience(audience, filterRequest));
        return response;
    }
}
