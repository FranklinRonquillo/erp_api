package co.com.flexiespumas.erp.responses.utils;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.audience.Audience;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AudienceResponse {
    private Long id;
    private List<Long> estOrgIds;
    private List<Long> estGeoIds;
    private Long storeId;
    private Long workPositionCategoryId;
    private Long groupId;
    private Boolean approvalManager;
    private Long profileId;

    public AudienceResponse(Audience audience) {
        this.id = audience.getId();
        this.estOrgIds = audience.getEstOrgIds();
        this.estGeoIds = audience.getEstGeoIds();
        this.storeId = audience.getStoreId();
        this.workPositionCategoryId = audience.getWorkPositionCategoryId();
        this.groupId = audience.getGroupId();
        this.approvalManager = audience.getApprovalManager();
        this.profileId = audience.getProfileId();
    }
}