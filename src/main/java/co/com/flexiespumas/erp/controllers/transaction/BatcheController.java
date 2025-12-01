package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.product.Batche;
import co.com.flexiespumas.erp.request.transaction.BatcheRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.BatcheService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/batches")
public class BatcheController {

    @Autowired
    BatcheService batcheService;

    // Metodos GET

    /**
     * Find all batches default response.
     *
     * @return the batches
     */
    /* Metodo utilizado para listar todas las batches existentes */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Batche>> findAllBatches() {
        return new DefaultResponse<>(batcheService.findAllBatches());
    }

    /**
     * Find batche by id default response.
     *
     * @param batcheId the batche id
     * @return the batche
     */
    /* Metodo utilizado para obtener el detalle de una batch por medio de su Id */
    @GetMapping(path = "/{batcheId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Batche> findBatcheById(@PathVariable Long batcheId) {
        return new DefaultResponse<>(batcheService.findBatcheById(batcheId));
    }

    // @GetMapping(path = "/{productId}/details", produces =
    // {MediaType.APPLICATION_JSON_VALUE})
    // public DefaultResponse findAllBatchesByProduct(@PathVariable Long productId)
    // {
    // return new
    // DefaultResponse(batcheService.findAllBatchesByProductDetails(productId));
    // }

    // Metodos POST

    /**
     * Create batche default response.
     *
     * @param batcheRequest the batche info request
     * @return batche created
     */
    /* Metodo para registrar un nuevo batche */
    @PostMapping(path = "/product/{productId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Batche> createBatche(
            @Valid @RequestBody BatcheRequest batcheRequest,
            @PathVariable Long productId) {
        return new DefaultResponse<>(batcheService.createBatcheProduct(batcheRequest, productId));
    }

    // Metodos PUT

    /**
     * Update batche default response.
     *
     * @param batcheRequest the batche info request
     * @param batcheId      the batche id
     * @return batche updated
     */
    /* Metodo para actualizar un batche existente por su Id */
    @PutMapping(path = "/{batcheId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Batche> updateBatche(@Valid @RequestBody BatcheRequest batcheRequest,
            @PathVariable Long batcheId) {
        return new DefaultResponse<>(batcheService.updateBatche(batcheRequest, batcheId));
    }

}
