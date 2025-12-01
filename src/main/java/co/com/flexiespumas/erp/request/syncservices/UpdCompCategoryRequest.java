package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import co.com.flexiespumas.erp.request.utils.NameRequest;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdCompCategoryRequest {
    private List<Long> masterProfileIds;
    private SimplyEntityRequest compCategory;
    private NameRequest status;
}
