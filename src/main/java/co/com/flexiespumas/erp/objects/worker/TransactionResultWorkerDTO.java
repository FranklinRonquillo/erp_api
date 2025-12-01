package co.com.flexiespumas.erp.objects.worker;

import co.com.flexiespumas.erp.entities.product.Batche;
import co.com.flexiespumas.erp.entities.transaction.Transaction;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionResultWorkerDTO {
    private Long id;
    private Batche batche;
    private Long quantity;

    public TransactionResultWorkerDTO(Transaction transaction) {
        this.id = transaction.getId();
        this.batche = transaction.getBatche();
        this.quantity = transaction.getQuantity();
    }
}
