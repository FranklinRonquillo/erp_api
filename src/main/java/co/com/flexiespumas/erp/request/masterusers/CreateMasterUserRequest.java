package co.com.flexiespumas.erp.request.masterusers;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateMasterUserRequest {

    @NotBlank
    private String name;

    @NotNull
    private Long userTypeId;
    private String email;
    private Long roleId;
    private Long statusId;
}
