package co.com.flexiespumas.erp.request.profiles;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdstatusRequest {

    @NotNull(message = "The status cannot be null")
    private Long statusId;
}
