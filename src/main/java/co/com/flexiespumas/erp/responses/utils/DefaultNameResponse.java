package co.com.flexiespumas.erp.responses.utils;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserStatus;
import co.com.flexiespumas.erp.projections.users.ModuleProjection;
import co.com.flexiespumas.erp.entities.user.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DefaultNameResponse {
    private Long id;
    private String name;
    private String label;

    public DefaultNameResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public DefaultNameResponse(MasterUserStatus userStatus) {
        this.id = userStatus.getId();
        this.name = userStatus.getName();
    }

    public DefaultNameResponse(Role role) {
        this.id = role.getId();
        this.name = role.getName();
    }

    public DefaultNameResponse(Module module) {
            this.id = module.getId();
            this.name = module.getName();
            this.label = module.getLabel();
    }

    public DefaultNameResponse(ModuleProjection moduleProjection) {
        this.id = moduleProjection.getId();
        this.label = moduleProjection.getLabel();
    }
}
