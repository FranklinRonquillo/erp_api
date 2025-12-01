package co.com.flexiespumas.erp.responses.integrations;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@JsonIgnoreProperties(ignoreUnknown = true)
public class IntegAutoProfDetResponse {

    private String email;
    private String employeeCode;
    private String optionalExternalId;
    private String errors;
}