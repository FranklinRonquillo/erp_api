package co.com.flexiespumas.erp.request.utils;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ListAudienceRequest {
    @NotEmpty(message = "The audienceRequests cannot be empty or null")
    private List<AudienceRequest> audienceRequests;
}
