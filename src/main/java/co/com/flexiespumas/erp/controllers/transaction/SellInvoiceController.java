package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.SellInvoice;
import co.com.flexiespumas.erp.request.CodeRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.SellInvoiceService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sell-invoices")
public class SellInvoiceController {

    @Autowired
    SellInvoiceService sellInvoiceService;

    // Metodos GET

    /**
     * Find all active sell invoices default response.
     *
     * @return the active sell invoices
     */
    /*
     * Metodo utilizado para listar todos las facturas de venta activas existentes
     */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<SellInvoice>> findAllSellInvoices() {
        return new DefaultResponse<>(sellInvoiceService.findAllActiveSellInvoices());
    }

    /**
     * Find sell invoice by id default response.
     *
     * @param sellInvoiceId the sell invoice id
     * @return the sell invoice
     */
    /*
     * Metodo utilizado para obtener el detalle de una factura de venta por medio de
     * su Id
     */
    @GetMapping(path = "/{sellInvoiceId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SellInvoice> findSellInvoiceById(@PathVariable Long sellInvoiceId) {
        return new DefaultResponse<>(sellInvoiceService.findSellInvoiceById(sellInvoiceId));
    }

    /**
     * Verify using sell invoice default response.
     *
     * @param sellInvoiceId the sell invoice id
     * @return status
     */
    /* Metodo para verificar si la factura de venta se encuentra en uso */
    @GetMapping(path = "/{sellInvoiceId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingSellInvoice(@PathVariable Long sellInvoiceId) {
        return new DefaultResponse<>(sellInvoiceService.verifyUsingSellInvoice(sellInvoiceId));
    }

    // Metodos POST

    /**
     * Create sell invoice default response.
     *
     * @param codeRequest the sell invoice info request
     * @return the sell invoice created
     */
    /* Metodo para registrar una nueva factura de venta */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SellInvoice> createSellInvoice(@Valid @RequestBody CodeRequest codeRequest) {
        return new DefaultResponse<>(sellInvoiceService.createSellInvoice(codeRequest));
    }

    // Metodos PUT

    /**
     * Update sell invoice default response.
     *
     * @param updateCodeRequest the update sell invoice request
     * @param sellInvoiceId     the sell invoice id
     * @return the sell invoice updated
     */
    /* Metodo para actualizar una factura de venta existente por su Id */
    @PutMapping(path = "/{sellInvoiceId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SellInvoice> updateSellInvoice(@Valid @RequestBody CodeRequest updateCodeRequest,
            @PathVariable Long sellInvoiceId) {
        return new DefaultResponse<>(sellInvoiceService.updateSellInvoice(updateCodeRequest, sellInvoiceId));
    }

    // Metodos DELETE

    /**
     * Delete sell invoice by id default response.
     *
     * @param sellInvoiceId the sell invoice id
     * @return the sell invoice deleted
     */
    /* Metodo para eliminar una factura de venta existente por medio de su Id */
    @DeleteMapping(path = "/{sellInvoiceId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SellInvoice> deleteSellInvoiceById(@PathVariable Long sellInvoiceId) {
        return new DefaultResponse<>(sellInvoiceService.deleteSellInvoiceById(sellInvoiceId));
    }
}
