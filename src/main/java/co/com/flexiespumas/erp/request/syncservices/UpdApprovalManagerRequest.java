package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdApprovalManagerRequest {
    private Long masterProfileId;
    private Long approvalManagerProfileId;
}
