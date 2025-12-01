package co.com.flexiespumas.erp.projections.integrations;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class IntegProfMonStick {

    private LocalDate date;
    
    private Long pendings;

    private Long registered;
    
    private Long errorWithProfile;
    
    private Long errorWithPlatform;

    public IntegProfMonStick() {
        this.pendings = 0L;
        this.registered = 0L;
        this.errorWithProfile = 0L;
        this.errorWithPlatform = 0L;
    }
}