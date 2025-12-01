package co.com.flexiespumas.erp.request.inventory;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class MeasureUnitRequest {
    @NotBlank(message = "The name cannot be empty or null")
    private String name;
    @NotBlank(message = "The abbr cannot be empty or null")
    private String abbr;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbbr() {
        return abbr;
    }

    public void setAbbr(String abbr) {
        this.abbr = abbr;
    }
}
