package co.com.flexiespumas.erp.request.user;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record RoleRequest(@NotBlank(message = "The name is required")
                          @Size(min = 1, max = 255, message = "The name must be between 1 and 255 characters")
                          @JsonDeserialize(using = SpaceDeserializer.class)
                          String name,
                          @Size(min = 1, max = 255, message = "The description must be between 1 and 255 characters")
                          @JsonDeserialize(using = SpaceDeserializer.class)
                          String description,
                          Set<Long> tagIds) {
}
