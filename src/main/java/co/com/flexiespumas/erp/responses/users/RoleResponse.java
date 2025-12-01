package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.user.*;
import co.com.flexiespumas.erp.responses.utils.AudienceResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleResponse {
    private Long id;
    private String name;
    private String description;
    private Set<TagResponse> tags;
    private List<ModuleResponse> modules;
    private List<AudienceResponse> audiences;

    public RoleResponse(Role role) {
        this.id = role.getId();
        this.name = role.getName();
        this.description = role.getDescription();
        this.tags = role.getRoleTags() != null ? role.getRoleTags().stream()
                .map(rt -> new TagResponse(rt.getTag()))
                .collect(Collectors.toSet()) : null;
        this.audiences = role.getAudiences() != null ? role.getAudiences().stream()
                .map(AudienceResponse::new)
                .toList() : null;
    }

    public RoleResponse(Role role, List<ModuleResponse> modules) {
        this.id = role.getId();
        this.name = role.getName();
        this.description = role.getDescription();
        this.tags = role.getRoleTags() != null ? role.getRoleTags().stream()
                .map(rt -> new TagResponse(rt.getTag()))
                .collect(Collectors.toSet()) : null;
        this.audiences = role.getAudiences() != null ? role.getAudiences().stream()
                .map(AudienceResponse::new)
                .toList() : null;
        this.modules = modules;
    }
}
