package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.Transaction;
import co.com.flexiespumas.erp.request.transaction.TransactionRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.TransactionService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    // Metodos GET

    /**
     * Find all transactions default response.
     *
     * @return the transactions
     */
    /* Metodo utilizado para listar todas las transacciones */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Transaction>> findAllTransactions() {
        return new DefaultResponse<>(transactionService.findAllTransactions());
    }

    /**
     * Find all transactions by product id default response.
     *
     * @param productId the product id
     * @return the transactions
     */
    /* Metodo utilizado para listar todas las transacciones de un producto */
    @GetMapping(path = "/{productId}/details", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Transaction>> findAllTransactionsByProductId(@PathVariable Long productId) {
        return new DefaultResponse<>(transactionService.findAllTransactionsByProductId(productId));
    }

    /**
     * Find transaction by id.
     *
     * @param transactionId the transaction id
     * @return the transaction by id
     */
    @GetMapping(path = "/{transactionId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> findTransactionById(@PathVariable Long transactionId) {
        return new DefaultResponse<>(transactionService.findTransactionById(transactionId));
    }

    // Metodos POST

    /**
     * Create transaction.
     *
     * @param transactionRequest the transaction request
     * @param productId          the product id
     * @return the default response
     */
    /* Metodo para registrar una nueva transacción */
    @PostMapping(path = "/{productId}", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> createTransaction(@Valid TransactionRequest transactionRequest,
            @PathVariable Long productId) {
        return new DefaultResponse<>(transactionService.createTransaction(transactionRequest, productId));
    }

    // Metodos PUT

    /**
     * Update transaction.
     *
     * @param updateTransactionRequest the update transaction request
     * @param transactionId            the transaction id
     * @return the default response
     */
    /* Metodo para actualizar una transacción existente por su Id */
    @PutMapping(path = "/{transactionId}", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> updateTransaction(@Valid TransactionRequest updateTransactionRequest,
            @PathVariable Long transactionId) {
        return new DefaultResponse<>(transactionService.updateTransaction(updateTransactionRequest, transactionId));
    }

    // Metodos DELETE

    /**
     * Delete transaction by id.
     *
     * @param transactionId the transaction id
     * @return the default response
     */
    /* Metodo para eliminar una transacción existente por su Id */
    @DeleteMapping(path = "/{transactionId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> deleteTransactionById(@PathVariable Long transactionId) {
        return new DefaultResponse<>(transactionService.deleteTransactionById(transactionId));
    }
}
