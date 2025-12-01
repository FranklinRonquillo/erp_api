package co.com.flexiespumas.erp.request.worker;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class ProcessMORequest {
    @NotBlank(message = "The cancellation description cannot be empty or null")
    private String description;
    private Long formulaStepId;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getFormulaStepId() {
        return formulaStepId;
    }

    public void setFormulaStepId(Long formulaStepId) {
        this.formulaStepId = formulaStepId;
    }
}
