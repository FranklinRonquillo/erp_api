package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.request.utils.NameRequest;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdWorkPosCategoryRequest {
    private List<Long> masterProfileIds;
    private SimplyEntityRequest workPosCategory;
    private NameRequest status;
}
