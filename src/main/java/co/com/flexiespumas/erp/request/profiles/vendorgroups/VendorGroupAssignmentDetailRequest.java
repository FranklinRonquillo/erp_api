package co.com.flexiespumas.erp.request.profiles.vendorgroups;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@JsonIgnoreProperties(ignoreUnknown = true)
public class VendorGroupAssignmentDetailRequest {

    private Long masterProfileId;
    private String vendorGroupCode;
}
