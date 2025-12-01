package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SimplyEntityRequest {

    @NotNull(message = "The id cannot be null")
    private Long id;

    @NotNull(message = "The code cannot be null")
    private String code;

    @NotNull(message = "The denomination cannot be null")
    private String denomination;
}
