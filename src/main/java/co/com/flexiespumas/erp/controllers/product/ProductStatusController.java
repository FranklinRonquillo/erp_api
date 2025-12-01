package co.com.flexiespumas.erp.controllers.product;

import co.com.flexiespumas.erp.entities.product.ProductStatus;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.inventory.ProductStatusService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products-status")
public class ProductStatusController {

    @Autowired
    ProductStatusService productStatusService;

    // Metodos GET

    /**
     * Find all product status default response.
     *
     * @return product status list
     */
    /* Metodo utilizado para listar todos los estados de producto */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ProductStatus>> findAllProductStatus() {
        return new DefaultResponse<>(productStatusService.findAllProductStatus());
    }

    /**
     * Find product status by id default response.
     *
     * @param productStatusId the product status id
     * @return product status detail
     */
    /*
     * Metodo utilizado para obtener el detalle de un estado de producto por medio
     * de su Id
     */
    @GetMapping(path = "/{productStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductStatus> findProductStatusById(@PathVariable Long productStatusId) {
        return new DefaultResponse<>(productStatusService.findProductStatusById(productStatusId));
    }

    /**
     * Find product status by name default response.
     *
     * @param name
     * @return
     */
    /* Metodo utilizado para obtener un estado de producto por medio de su nombre */
    // @GetMapping(path = "/getByName")
    // public DefaultResponse findProductStatusByName(@RequestParam String name) {
    // return new
    // DefaultResponse(productStatusService.findProductStatusByName(name));
    // }

    // Metodos POST

    /**
     * Create product status default response.
     *
     * @param nameRequest the product status info request
     * @return product status created
     */
    /* Metodo para registrar un nuevo estado de producto */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductStatus> createProductStatus(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(productStatusService.createProductStatus(nameRequest));
    }

    @PutMapping(path = "/{productStatusId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductStatus> updateProductStatus(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long productStatusId) {
        return new DefaultResponse<>(productStatusService.updateProductStatus(updateNameRequest, productStatusId));
    }

    @DeleteMapping(path = "/{productStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductStatus> deleteProductStatusById(@PathVariable Long productStatusId) {
        return new DefaultResponse<>(productStatusService.deleteProductStatusById(productStatusId));
    }
}
