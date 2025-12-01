package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.projections.users.ModPermTypeProjection;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModPermTypeResponse {
    private Long id;
    private String moduleName;
    private List<String> permissionsTypes;

    public ModPermTypeResponse(Long id, String moduleName, Object permissionsTypes) {
        this.id = id;
        this.moduleName = moduleName;
        this.permissionsTypes = Arrays.asList(permissionsTypes.toString().split(","));
    }

    public ModPermTypeResponse(ModPermTypeProjection modPermTypeProjection) {
        this.id = modPermTypeProjection.getId();
        this.moduleName = modPermTypeProjection.getName();
        this.permissionsTypes = Arrays.asList(modPermTypeProjection.getPermissionTypes().split(","));
    }
}
