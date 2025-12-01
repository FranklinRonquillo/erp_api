package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.user.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleBasicResponse {
    private Long id;
    private String roleName;
    private List<ModPermTypeResponse> modules;
    private String isUsed;

    public RoleBasicResponse(Role role) {
        this.id = role.getId();
        this.roleName = role.getName();
    }
}
