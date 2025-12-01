package co.com.flexiespumas.erp.objects.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthorizationObject {
    private List<ModPermAuthObject> modules;

    public AuthorizationObject(List<ModPermAuthObject> modules) {
        if (modules != null && !modules.isEmpty()) {
            this.modules = modules;
        } else {
            this.modules = new ArrayList<>();
        }
    }
}
