package co.com.flexiespumas.erp.request.profiles;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class UsernameCodeRequest {
    @NotEmpty(message = "The list of usernameCodes must not be empty or null")
    List<String> usernameCodes;
}
