package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParentRequest {
    @NotBlank(message = "The name cannot be empty or null")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String name;
    private Long parentId;
}
