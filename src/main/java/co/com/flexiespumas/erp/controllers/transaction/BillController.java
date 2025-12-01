package co.com.flexiespumas.erp.controllers.transaction;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.flexiespumas.erp.entities.transaction.Bill;
import co.com.flexiespumas.erp.request.transaction.BillRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.BillService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/bills")
public class BillController {

    @Autowired
    BillService billService;

    // Metodos GET

    /**
     * Find all bills default response.
     *
     * @return the bills
     */
    /* Metodo utilizado para listar todas las bills existentes */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Bill>> findAllBillss() {
        return new DefaultResponse<>(billService.findAllBills());
    }

    /**
     * Find bill by id default response.
     *
     * @param billId the bill id
     * @return the bill
     */
    /* Metodo utilizado para obtener el detalle de una bill por medio de su Id */
    @GetMapping(path = "/{billId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Bill> findBillById(@PathVariable Long billId) {
        return new DefaultResponse<>(billService.findBillById(billId));
    }

    // Metodos POST

    /**
     * Create bill default response.
     *
     * @param billRequest the bill info request
     * @return the bill created
     */
    /* Metodo para registrar una nueva bill */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Bill> createBill(@Valid @RequestBody BillRequest billRequest) {
        return new DefaultResponse<>(billService.createBill(billRequest));
    }

    // Metodos PUT 

    /**
     * Update bill default response.
     *
     * @param billRequest the bill info request
     * @param billId      the bill id
     * @return the bill updated
     */
    /* Metodo para actualizar una bill existente por su Id */
    @PutMapping(path = "/{billId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Bill> updateBill(@Valid @RequestBody BillRequest billRequest,
            @PathVariable Long billId) {
        return new DefaultResponse<>(billService.updateBill(billRequest, billId));
    }

    // Metodos PATCH

    /**
     * Update bill status default response.
     *
     * @param billId the bill id
     * @return the bill status updated
     */
    /* Metodo para actualizar el estado de una bill existente por su Id */
    @PatchMapping(path = "/{billId}/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Bill> updateStatusBill(@PathVariable Long billId) {
        return new DefaultResponse<>(billService.updateStatusBill(billId));
    }

    // Metodos DELETE

    /**
     * Delete bill by id default response.
     *
     * @param billId the bill id
     * @return the bill deleted
     */
    /* Metodo para eliminar una bill existente por medio de su Id */
    @DeleteMapping(path = "/{billId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Bill> deleteBillById(@PathVariable Long billId) {
        return new DefaultResponse<>(billService.deleteBillById(billId));
    }
}
