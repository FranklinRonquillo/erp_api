package co.com.flexiespumas.erp.responses.integrations;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegProfMonDonutResponse {
    
    private List<String> labels;
    private List<Long> data;
    private List<Double> percents;
}