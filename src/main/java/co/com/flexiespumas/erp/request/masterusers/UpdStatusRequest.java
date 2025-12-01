package co.com.flexiespumas.erp.request.masterusers;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdStatusRequest {

    @NotNull(message = "The status cannot be null")
    private Long statusId;
}
