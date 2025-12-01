package co.com.flexiespumas.erp.objects.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProdStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MOChangeProdStatusDTO {
    private ManufactOrderProdStatus mOPreviousProdStatus;
    private ManufactOrderProdStatus mOUpdatedProdStatus;
}
