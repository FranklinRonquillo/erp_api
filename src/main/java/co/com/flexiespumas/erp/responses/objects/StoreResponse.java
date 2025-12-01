package co.com.flexiespumas.erp.responses.objects;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class StoreResponse {
    private String code;
    private String denomination;
    private String zipcode;
    private Long georefDistance;
    private Double latitude;
    private Double longitude;
    private Map<String, String> country;
    private Map<String, String> state;
    private Map<String, String> city;

    public StoreResponse(
        String code, 
        String denomination, 
        String zipcode, 
        Long georefDistance, 
        Double latitude,
        Double longitude) {
            
        this.code = code;
        this.denomination = denomination;
        this.zipcode = zipcode;
        this.georefDistance = georefDistance;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}