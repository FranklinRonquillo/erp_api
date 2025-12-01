package co.com.flexiespumas.erp.responses.integrations;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IntegProfMonSticksResponse {
    private List<LocalDate> days;
    private List<IntegProfMonDataSetResponse> dataSet;

    public IntegProfMonSticksResponse() {
        this.days = new ArrayList<>();
        this.dataSet = new ArrayList<>();
    }
}