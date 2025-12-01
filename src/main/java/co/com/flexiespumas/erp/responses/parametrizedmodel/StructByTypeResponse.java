package co.com.flexiespumas.erp.responses.parametrizedmodel;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StructByTypeResponse {
    private Long orgEntityTypeId;
    private List<List<Long>> detailsIds;

    public StructByTypeResponse(Long orgEntityTypeId, List<List<Long>> detailsIds) {
        this.orgEntityTypeId = orgEntityTypeId;
        this.detailsIds = detailsIds;
    }
}