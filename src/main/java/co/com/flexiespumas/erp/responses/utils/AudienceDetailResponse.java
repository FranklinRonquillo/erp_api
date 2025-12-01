package co.com.flexiespumas.erp.responses.utils;

import co.com.flexiespumas.erp.enums.utils.OrgEntityEnum;
import co.com.flexiespumas.erp.projections.roles.AudienceProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AudienceDetailResponse {

    private Long id;
    private String usernameCode;
    private String profileFullName;
    private String workPositionCategoryDenomination;
    private String departmentName;
    private String storeDenomination;

    public AudienceDetailResponse(AudienceProjection audienceProjection) {
        this.id = audienceProjection.getId();
        this.usernameCode = audienceProjection.getUsernameCode();
        this.profileFullName = audienceProjection.getFullName();
        this.workPositionCategoryDenomination = audienceProjection.getWorkPositionCategoryDenomination();
        this.departmentName = this.extractDepartmentAt(audienceProjection.getDepartmentName(),
                Math.toIntExact(OrgEntityEnum.DEPARTMENT.getDepth()));
        this.storeDenomination = audienceProjection.getStoreDenomination();
    }

    private String extractDepartmentAt(String departmentName, int position) {
        if (departmentName == null || departmentName.isBlank()) {
            return null;
        }

        String clean = departmentName.replaceAll("[\\[\\]]", "").trim();
        if (clean.isEmpty()) {
            return null;
        }

        String[] parts = clean.split("\\s*,\\s*");
        return position < parts.length ? parts[position] : null;
    }
}
