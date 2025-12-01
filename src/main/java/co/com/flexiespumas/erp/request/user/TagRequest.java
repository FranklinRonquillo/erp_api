package co.com.flexiespumas.erp.request.user;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TagRequest(@NotBlank(message = "The name is required")
                         @Size(min = 1, max = 255, message = "The name must be between 1 and 255 characters")
                         @JsonDeserialize(using = SpaceDeserializer.class)
                         String name,
                         @NotBlank(message = "The color is required")
                         @JsonDeserialize(using = SpaceDeserializer.class)
                         String color) {
}
