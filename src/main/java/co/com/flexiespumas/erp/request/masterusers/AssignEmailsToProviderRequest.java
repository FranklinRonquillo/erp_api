package co.com.flexiespumas.erp.request.masterusers;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssignEmailsToProviderRequest {
    private Long linkedEntityId;
    private MasterUserRequest toCreate;
    private Set<Long> toActivate;
    private Set<Long> toDeactivate;
}
