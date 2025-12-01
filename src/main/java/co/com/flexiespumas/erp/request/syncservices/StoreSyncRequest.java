package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import co.com.flexiespumas.erp.request.utils.NameRequest;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoreSyncRequest {
    private Long id;
    private String code;
    private String denomination;
    private String zipcode;
    private String country;
    private String state;
    private String city;
    private Long geofenceDistance;
    private Double latitude;
    private Double longitude;
    private SimplyEntityRequest costCenter;
    private NameRequest status;
}