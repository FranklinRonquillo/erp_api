package co.com.flexiespumas.erp.request.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileRequest {
    private String id;
    private String url;
    @NotBlank(message = "The name cannot be empty or null")
    private String name;
    @NotBlank(message = "The type cannot be empty or null")
    private String type;
    private String description;
    @NotBlank(message = "The key cannot be empty or null")
    private String key;
    private String bucketName;
}
