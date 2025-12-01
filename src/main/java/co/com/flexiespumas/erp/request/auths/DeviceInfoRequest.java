package co.com.flexiespumas.erp.request.auths;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceInfoRequest {
    private String deviceName;
    private String model;
    private String brand;
    private Integer deviceYear;
    private String deviceType;
    private String osName;
    private String osVersion;
}
