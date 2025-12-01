package co.com.flexiespumas.erp.request.user;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FilterProfiles {
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String search;
    private Set<Long> groupIds;
}
