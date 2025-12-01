package co.com.flexiespumas.erp.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    @NotBlank(message = "The name cannot be empty or null")
    private String firstName;
    @NotBlank(message = "The lastName cannot be empty or null")
    private String lastName;
    @NotBlank(message = "The email cannot be empty or null")
    private String email;
    @NotBlank(message = "The password cannot be empty or null")
    private String password;
    @NotNull(message = "The personalIdType cannot be null")
    private Long personalIdType;
    @NotBlank(message = "The personalId cannot be empty or null")
    private String personalId;
}