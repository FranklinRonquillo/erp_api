package co.com.flexiespumas.erp.request.profiles.vendorgroups;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@AllArgsConstructor
@NoArgsConstructor

@JsonIgnoreProperties(ignoreUnknown = true)
public class VendorGroupAssignmentsRequest {

    private List<VendorGroupAssignmentDetailRequest> vendorGroupAssignments;
}