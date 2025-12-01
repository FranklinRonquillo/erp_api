package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkPositionRequest {

    @NotNull(message = "The workposition id cannot be null")
    private Long id;

    @NotNull(message = "The workposition code cannot be null")
    @NotEmpty(message = "The workposition code cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String code;

    @NotNull(message = "The workposition denomination cannot be null")
    @NotEmpty(message = "The workposition denomination cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String denomination;

    @NotNull(message = "The workposition geographicStructure cannot be null")
    @NotEmpty(message = "The workposition geographicStructure cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String geographicStructure;

    @NotNull(message = "The workposition organizationalStructure cannot be null")
    @NotEmpty(message = "The workposition organizationalStructure cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String organizationalStructure;
}