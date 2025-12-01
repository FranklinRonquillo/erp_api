package co.com.flexiespumas.erp.projections.integrations;

import co.com.flexiespumas.erp.entities.integrations.IntegrationProfilesSolicitude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegProfMonitoring {

    private IntegSimple integration;

    private IntegrationProfilesSolicitude solicitude;

    private Long total;
    
    private Long pendings;

    private Long registered;
    
    private Long errorWithProfile;
    
    private Long errorWithPlatform;
}