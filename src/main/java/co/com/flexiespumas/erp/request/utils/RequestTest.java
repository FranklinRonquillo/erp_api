package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class RequestTest {
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String fieldTest;
    @JsonDeserialize(using = SpaceDeserializer.class)
    private Map<String, Object> modelFieldTest;
    @JsonDeserialize(using = SpaceDeserializer.class)
    private List<String> listTest;
}
