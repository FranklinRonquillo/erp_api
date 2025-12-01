package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdManagers {
    private Long masterProfileId;
    private Long approvalManagerProfileId;
    private Long humanCapitalManagerProfileId;
}
