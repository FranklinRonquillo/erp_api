package co.com.flexiespumas.erp.request.manufactorder;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
public class AggregateMOProdAltRequest {
    @NotNull(message = "The field formulaStepId is mandatory")
    private Long formulaStepId;
//    private List<Long> alternatives;
}
