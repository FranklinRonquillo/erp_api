package co.com.flexiespumas.erp.responses.objects;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkPositionResponse {
    private String code;
    private String denomination;
    private WorkPosCatResponse workPositionCategory;
    private CostCenterResponse costCenter;
    private StoreResponse store;

    public WorkPositionResponse(String code, String denomination) {
        this.code = code;
        this.denomination = denomination;
    }
}