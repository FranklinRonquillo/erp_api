package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GroupAssignRequest {
    private List<Long> profileIds;
    private List<Long> deletedProfileIds;
    private boolean deletedAllProfiles;
    private Long groupId;
}