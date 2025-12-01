package co.com.flexiespumas.erp.objects.worker;

import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.transaction.Transaction;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResultProductDTO {
    private Product product;
    private TransactionResultWorkerDTO transaction;

    public ResultProductDTO(Transaction transaction) {
        this.product = transaction.getBatche().getProduct();
        this.transaction = new TransactionResultWorkerDTO(transaction);
    }
}
