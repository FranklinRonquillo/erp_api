package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.request.utils.NameRequest;
import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdWorkPosRequest {
    private @Valid WorkPosRequest workPosition;
    private @Valid SimplyEntityRequest compTab;
    private @Valid SimplyEntityRequest compCategory;
    private @Valid SimplyEntityRequest workPosCategory;
    private String geographyStructIds;
    private String geographyStructNames;
    private String organizativeStructIds;
    private String organizativeStructNames;
    private List<Long> masterProfileIds;
    private @Valid SimplyEntityRequest costCenter;
    private @Valid StoreSyncRequest store;
    private NameRequest status;
}