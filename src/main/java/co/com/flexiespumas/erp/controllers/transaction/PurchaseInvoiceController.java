package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.PurchaseInvoice;
import co.com.flexiespumas.erp.request.CodeRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.PurchaseInvoiceService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchase-invoices")
public class PurchaseInvoiceController {

    @Autowired
    PurchaseInvoiceService purchaseInvoiceService;

    // Metodos GET

    /**
     * Find all active purchase invoices default response.
     *
     * @return the active purchase invoices
     */
    /*
     * Metodo utilizado para listar todos las facturas de compra activas existentes
     */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<PurchaseInvoice>> findAllPurchaseInvoices() {
        return new DefaultResponse<>(purchaseInvoiceService.findAllActivePurchaseInvoices());
    }

    /**
     * Find purchase invoice by id default response.
     *
     * @param purchaseInvoiceId the purchase invoice id
     * @return the purchase invoice
     */
    /*
     * Metodo utilizado para obtener el detalle de una factura de compra por medio
     * de su Id
     */
    @GetMapping(path = "/{purchaseInvoiceId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PurchaseInvoice> findPurchaseInvoiceById(@PathVariable Long purchaseInvoiceId) {
        return new DefaultResponse<>(purchaseInvoiceService.findPurchaseInvoiceById(purchaseInvoiceId));
    }

    /**
     * Verify using purchase invoice default response.
     *
     * @param purchaseInvoiceId the purchase invoice id
     * @return status
     */
    /* Metodo para verificar si la factura de compra se encuentra en uso */
    @GetMapping(path = "/{purchaseInvoiceId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingPurchaseInvoice(@PathVariable Long purchaseInvoiceId) {
        return new DefaultResponse<>(purchaseInvoiceService.verifyUsingPurchaselInvoice(purchaseInvoiceId));
    }

    // Metodos POST

    /**
     * Create purchase invoice default response.
     *
     * @param codeRequest the purchase invoice info request
     * @return the purchase invoice created
     */
    /* Metodo para registrar una nueva factura de compra */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PurchaseInvoice> createPurchaseInvoice(@Valid @RequestBody CodeRequest codeRequest) {
        return new DefaultResponse<>(purchaseInvoiceService.createPurchaseInvoice(codeRequest));
    }

    // Metodos PUT

    /**
     * Update purchase invoice default response.
     *
     * @param updateCodeRequest the update purchase invoice request
     * @param purchaseInvoiceId the purchase invoice id
     * @return the purchase invoice updated
     */
    /* Metodo para actualizar una factura de compra existente por su Id */
    @PutMapping(path = "/{purchaseInvoiceId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PurchaseInvoice> updatePurchaseInvoice(@Valid @RequestBody CodeRequest updateCodeRequest,
            @PathVariable Long purchaseInvoiceId) {
        return new DefaultResponse<>(
                purchaseInvoiceService.updatePurchaseInvoice(updateCodeRequest, purchaseInvoiceId));
    }

    // Metodos DELETE

    /**
     * Delete purchase invoice by id default response.
     *
     * @param purchaseInvoiceId the purchase invoice id
     * @return the purchase invoice deleted
     */
    /* Metodo para eliminar una factura de compra existente por medio de su Id */
    @DeleteMapping(path = "/{purchaseInvoiceId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PurchaseInvoice> deletePurchaseInvoiceById(@PathVariable Long purchaseInvoiceId) {
        return new DefaultResponse<>(purchaseInvoiceService.deletePurchaseInvoiceById(purchaseInvoiceId));
    }
}
