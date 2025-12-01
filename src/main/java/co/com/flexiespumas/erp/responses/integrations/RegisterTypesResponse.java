package co.com.flexiespumas.erp.responses.integrations;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.integrations.IntegrationRegisterType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RegisterTypesResponse {
    private Long id;
    private String name;

    public RegisterTypesResponse(IntegrationRegisterType registerType) {
        this.id = registerType.getId();
        this.name = registerType.getName();
    }
}