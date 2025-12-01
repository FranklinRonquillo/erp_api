package co.com.flexiespumas.erp.request.user;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdUserStatusRequest {

    @NotNull(message = "The user cannot be null")
    Long userId;

    @NotBlank(message = "The email cannot be empty or null")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private Long userStatus;
}
