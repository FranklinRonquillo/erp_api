package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CostCenterRequest {

    @NotNull(message = "The costcenter id cannot be null")
    private Long id;

    @NotNull(message = "The costcenter code cannot be null")
    @NotEmpty(message = "The costcenter code cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String code;

    @NotNull(message = "The costcenter denomination cannot be null")
    @NotEmpty(message = "The costcenter denomination cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String denomination;
}