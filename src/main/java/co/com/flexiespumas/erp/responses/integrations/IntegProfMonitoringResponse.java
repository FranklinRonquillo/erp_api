package co.com.flexiespumas.erp.responses.integrations;

import org.springframework.data.domain.Page;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegProfMonitoringResponse {
    private Page<IntegProfMonTableResponse> table;
    
    private IntegProfMonDonutResponse donut;

    private IntegProfMonSticksResponse sticks;
}