package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FilterRequest {

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String column;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String order;
    
    private int page;
    private int size;

    public FilterRequest(int page, int size, String column, String order) {
        this.page = page;
        this.size = size;
        this.order = order;
        this.column = column;
    }

    public FilterRequest(String column, String order) {
        this.column = column;
        this.order = order;
    }
}