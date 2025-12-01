package co.com.flexiespumas.erp.responses.integrations;

import co.com.flexiespumas.erp.projections.integrations.IntegProfMonitoring;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegProfMonTableResponse {

    private IntegSimpleResponse integration;

    private IntegProfSolicitudeResponse solicitude;
    
    private Long total;
    
    private Long pendings;

    private Long registered;
    
    private Long errorWithProfile;
    
    private Long errorWithPlatform;

    public IntegProfMonTableResponse(IntegProfMonitoring integProfMonitoring) {
        this.integration = new IntegSimpleResponse(integProfMonitoring.getIntegration().getId(), integProfMonitoring.getIntegration().getName());
        this.solicitude = new IntegProfSolicitudeResponse(integProfMonitoring.getSolicitude());
        this.total = integProfMonitoring.getTotal();
        this.pendings = integProfMonitoring.getPendings();
        this.registered = integProfMonitoring.getRegistered();
        this.errorWithProfile = integProfMonitoring.getErrorWithProfile();
        this.errorWithPlatform = integProfMonitoring.getErrorWithPlatform();
    }
}