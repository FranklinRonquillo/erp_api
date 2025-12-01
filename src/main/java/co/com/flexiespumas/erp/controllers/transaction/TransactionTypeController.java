package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.TransactionType;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.TransactionTypeService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction-types")
public class TransactionTypeController {

    @Autowired
    TransactionTypeService transactionTypeService;

    // Metodos GET

    /**
     * Find all transaction types default response.
     *
     * @return the transaction type
     */
    /* Metodo utilizado para listar todos los tipos de transaccion */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<TransactionType>> findAllTransactionTypes() {
        return new DefaultResponse<>(transactionTypeService.findAllTransactionTypes());
    }

    /**
     * Find transaction type by id default response.
     *
     * @param transactionTypeId the transaction type id
     * @return the transaction type
     */
    /*
     * Metodo utilizado para obtener el detalle de un tipo de transaccion por medio
     * de su Id
     */
    @GetMapping(path = "/{transactionTypeId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionType> findTransactionTypeById(@PathVariable Long transactionTypeId) {
        return new DefaultResponse<>(transactionTypeService.findTransactionTypeById(transactionTypeId));
    }

    /**
     * Verify using transaction type default response.
     *
     * @param transactionTypeId the transaction type id
     * @return status
     */
    /* Metodo para verificar si el tipo de transaccion se encuentra en uso */
    @GetMapping(path = "/{transactionTypeId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingTransactionType(@PathVariable Long transactionTypeId) {
        return new DefaultResponse<>(transactionTypeService.verifyUsingTransactionType(transactionTypeId));
    }

    // Metodos POST

    /**
     * Create transaction type default response.
     *
     * @param nameRequest the transaction type info request
     * @return the transaction type created
     */
    /* Metodo para registrar un nuevo tipo de transaccion */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionType> createTransactionType(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(transactionTypeService.createTransactionType(nameRequest));
    }

    // Metodos PUT

    /**
     * Update transaction type default response.
     *
     * @param updateNameRequest the update transaction type request
     * @param transactionTypeId the transaction type id
     * @return the transaction type updated
     */
    /* Metodo para actualizar un tipo de transaccion existente por su Id */
    @PutMapping(path = "/{transactionTypeId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionType> updateTransactionType(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long transactionTypeId) {
        return new DefaultResponse<>(
                transactionTypeService.updateTransactionType(updateNameRequest, transactionTypeId));
    }

    // Metodos DELETE

    /**
     * Delete transaction type by id default response.
     *
     * @param transactionTypeId the transaction type id
     * @return the transaction type deleted
     */
    /* Metodo para eliminar un tipo de transaccion existente por medio de su Id */
    @DeleteMapping(path = "/{transactionTypeId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<TransactionType> deleteTransactionTypeById(@PathVariable Long transactionTypeId) {
        return new DefaultResponse<>(transactionTypeService.deleteTransactionTypeById(transactionTypeId));
    }

}
