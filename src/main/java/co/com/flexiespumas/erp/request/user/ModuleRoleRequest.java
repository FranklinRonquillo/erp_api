package co.com.flexiespumas.erp.request.user;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ModuleRoleRequest {
    @NotNull(message = "The moduleId cannot be null")
    private Long moduleId;
    private List<String> permissionTypes;
}
