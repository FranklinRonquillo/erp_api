package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.request.utils.NameRequest;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdStoreRequest {
    private List<Long> masterProfileIds;
    private SimplyEntityRequest costCenter;
    private StoreSyncRequest store;
    private NameRequest status;
}