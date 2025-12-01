package co.com.flexiespumas.erp.objects.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ModPermAuthObject {
    private String moduleName;
    private List<String> permissionsTypes;

    public ModPermAuthObject(ModPermTypeResponse modPermTypeResponse) {
        this.moduleName = modPermTypeResponse.getModuleName();
        this.permissionsTypes = modPermTypeResponse.getPermissionsTypes();
    }
}
