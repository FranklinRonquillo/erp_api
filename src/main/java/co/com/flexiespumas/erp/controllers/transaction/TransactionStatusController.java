package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.TransactionStatus;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.TransactionStatusService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction-status")
public class TransactionStatusController {

    @Autowired
    TransactionStatusService transactionStatusService;

    // Metodos GET

    /**
     * Find all transaction status default response.
     *
     * @return the transaction status
     */
    /* Metodo utilizado para listar todos los estados de transaccion */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<TransactionStatus>> findAllTransactionsStatus() {
        return new DefaultResponse<>(transactionStatusService.findAllTransactionsStatus());
    }

    /**
     * Find transaction status by id default response.
     *
     * @param transactionStatusId the transaction status id
     * @return the transaction status
     */
    /*
     * Metodo utilizado para obtener el detalle de un estado de transaccion por
     * medio de su Id
     */
    @GetMapping(path = "/{transactionStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionStatus> findTransactionStatusById(@PathVariable Long transactionStatusId) {
        return new DefaultResponse<>(transactionStatusService.findTransactionStatusById(transactionStatusId));
    }

    /**
     * Verify using transaction status default response.
     *
     * @param transactionStatusId the transaction status id
     * @return status
     */
    /* Metodo para verificar si el estado de transaccion se encuentra en uso */
    @GetMapping(path = "/{transactionStatusId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingTransactionStatus(@PathVariable Long transactionStatusId) {
        return new DefaultResponse<>(transactionStatusService.verifyUsingTransactionStatus(transactionStatusId));
    }

    // Metodos POST

    /**
     * Create transaction status default response.
     *
     * @param nameRequest the transaction status info request
     * @return the transaction status created
     */
    /* Metodo para registrar un nuevo estado de transaccion */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionStatus> createTransactionStatus(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(transactionStatusService.createTransactionStatus(nameRequest));
    }

    // Metodos PUT

    /**
     * Update transaction status default response.
     *
     * @param updateNameRequest   the update transaction status request
     * @param transactionStatusId the transaction status id
     * @return the transaction status updated
     */
    /* Metodo para actualizar un estado de transaccion existente por su Id */
    @PutMapping(path = "/{transactionStatusId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionStatus> updateTransactionStatus(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long transactionStatusId) {
        return new DefaultResponse<>(
                transactionStatusService.updateTransactionStatus(updateNameRequest, transactionStatusId));
    }

    // Metodos DELETE

    /**
     * Delete transaction status by id default response.
     *
     * @param transactionStatusId the transaction status id
     * @return the transaction status deleted
     */
    /* Metodo para eliminar un estado de transaccion existente por medio de su Id */
    @DeleteMapping(path = "/{transactionStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionStatus> deleteTransactionStatusById(@PathVariable Long transactionStatusId) {
        return new DefaultResponse<>(transactionStatusService.deleteTransactionStatusById(transactionStatusId));
    }
}
