package co.com.flexiespumas.erp.objects.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.request.utils.FileRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileDocument {
    private String id;
    private String url;
    private String name;
    private String type;
    private String description;
    private String key;
    private String bucketName;

    public FileDocument(FileRequest fileRequest) {
        this.id = fileRequest.getId();
        this.url = fileRequest.getUrl();
        this.name = fileRequest.getName();
        this.type = fileRequest.getType();
        this.description = fileRequest.getDescription();
        this.key = fileRequest.getKey();
        this.bucketName = fileRequest.getBucketName();
    }
}

