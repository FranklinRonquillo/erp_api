package co.com.flexiespumas.erp.request.auths;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ImeiRequest {
    @NotBlank(message = "The imei is required")
    private String imei;
}
