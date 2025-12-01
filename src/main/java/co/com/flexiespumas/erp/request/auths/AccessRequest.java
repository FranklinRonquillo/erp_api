package co.com.flexiespumas.erp.request.auths;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccessRequest {
    @NotBlank(message = "DataAccess token required")
    private String dataAccess;
}
