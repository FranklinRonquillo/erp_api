package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StoreRequest {

    @NotNull(message = "The store id cannot be null")
    private Long id;

    @NotNull(message = "The store code cannot be null")
    @NotEmpty(message = "The store code cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String code;

    @NotNull(message = "The store denomination cannot be null")
    @NotEmpty(message = "The store denomination cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String denomination;

    @NotNull(message = "The store zipcode cannot be null")
    @NotEmpty(message = "The store zipcode cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String zipcode;

    @NotNull(message = "The store country cannot be null")
    @NotEmpty(message = "The store country cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String country;

    @NotNull(message = "The store state cannot be null")
    @NotEmpty(message = "The store state cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String state;

    @NotNull(message = "The store city cannot be null")
    @NotEmpty(message = "The store city cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String city;

    @NotNull(message = "The store geofenceDistance cannot be null")
    private Long geofenceDistance;

    @NotNull(message = "The store latitude cannot be null")
    private Double latitude;

    @NotNull(message = "The store longitude cannot be null")
    private Double longitude;
}