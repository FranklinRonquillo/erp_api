package co.com.flexiespumas.erp.responses.integrations;

import java.util.List;
import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IntegProfMonDataSetResponse {
    private String label;
    
    private List<Long> data;
    
    private List<Double> percents;

    public IntegProfMonDataSetResponse(String label) {
        this.label = label;
        this.data = new ArrayList<>();
        this.percents = new ArrayList<>();
    }
}