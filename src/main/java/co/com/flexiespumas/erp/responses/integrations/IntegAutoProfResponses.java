package co.com.flexiespumas.erp.responses.integrations;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@JsonIgnoreProperties(ignoreUnknown = true)
public class IntegAutoProfResponses {

    private String platformKeyword;
    private List<IntegAutoProfDetResponse> registeredEmployees;
}