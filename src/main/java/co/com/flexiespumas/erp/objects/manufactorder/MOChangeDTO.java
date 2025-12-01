package co.com.flexiespumas.erp.objects.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MOChangeDTO {
    private MOChangeProdStatusDTO manufactOrderProdStatus;
    private MOChangeQuantityDTO quantity;
    private ManufactOrder manufactFrom;
    private MOChangeProductDTO product;
}
