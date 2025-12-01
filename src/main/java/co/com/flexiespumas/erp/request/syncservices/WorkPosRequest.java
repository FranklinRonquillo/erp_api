package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WorkPosRequest {
    @NotNull(message = "The workPositionId cannot be null")
    private Long id;
    @NotBlank(message = "The code cannot be null")
    private String code;
    @NotBlank(message = "The denomination cannot be null")
    private String denomination;
    private String workCenter;
    private Long approvalManagerId;
    private SimplyEntityRequest costCenter;
}