package co.com.flexiespumas.erp.responses.integrations;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.integrations.Platform;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformResponse {
    private Long id;
    private String name;

    public PlatformResponse(Platform platform) {
        this.id = platform.getId();
        this.name = platform.getName();
    }
}