package co.com.flexiespumas.erp.request.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AudienceRequest {
    private List<Long> estGeoIds;
    private List<Long> estOrgIds;
    private Long storeId;
    private Long workPosCatId;
    private Long groupId;
    private Boolean approvalManager;
    private Long profileId;
}