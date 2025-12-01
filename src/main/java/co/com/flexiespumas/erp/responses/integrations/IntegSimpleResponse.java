package co.com.flexiespumas.erp.responses.integrations;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegSimpleResponse {
    private Long id;

    private String name;
}