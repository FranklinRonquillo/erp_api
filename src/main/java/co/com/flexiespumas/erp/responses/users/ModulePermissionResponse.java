package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModulePermissionResponse {
    private String moduleName;
    private PermissionTypeResponse types;

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public PermissionTypeResponse getTypes() {
        return types;
    }

    public void setTypes(PermissionTypeResponse types) {
        this.types = types;
    }
}
