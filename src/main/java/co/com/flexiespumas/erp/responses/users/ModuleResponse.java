package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.*;
import co.com.flexiespumas.erp.entities.user.Module;
import co.com.flexiespumas.erp.projections.users.ModuleProjection;
import co.com.flexiespumas.erp.responses.utils.DefaultNameResponse;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModuleResponse extends DefaultNameResponse {
    private List<SubmoduleResponse> submodules;

    public ModuleResponse(Module module) {
        super(module);
    }

    public ModuleResponse(ModuleProjection moduleProjection, ObjectMapper objectMapper) {
        super(moduleProjection);
        try {
            this.submodules = objectMapper.readValue(moduleProjection.getSubmodules(), new TypeReference<>() {});
        } catch (Exception e) {
            this.submodules = List.of();
        }
    }
}