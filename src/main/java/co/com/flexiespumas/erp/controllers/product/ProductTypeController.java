package co.com.flexiespumas.erp.controllers.product;

import co.com.flexiespumas.erp.entities.product.ProductType;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.inventory.ProductTypeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product-types")
public class ProductTypeController {

    @Autowired
    private ProductTypeService productTypeService;

    // Metodos GET

    /**
     * Find all product types default response.
     *
     * @return product type list
     */
    /* Metodo utilizado para listar todos los tipos de producto */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ProductType>> findAllActiveProductTypes() {
        return new DefaultResponse<>(productTypeService.findAllActiveProductTypes());
    }

    /**
     * Find product type by id default response.
     *
     * @param productTypeId the product type id
     * @return product type detail
     */
    /*
     * Metodo utilizado para obtener el detalle de un tipo de producto por medio de
     * su Id
     */
    @GetMapping(path = "/{productTypeId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductType> findProductTypeById(@PathVariable Long productTypeId) {
        return new DefaultResponse<>(productTypeService.findProductTypeById(productTypeId));
    }

    // Metodos POST

    /**
     * Create product type default response.
     *
     * @param nameRequest
     * @return
     */
    /* Metodo para registrar un nuevo tipo de producto */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductType> createProductType(@RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(productTypeService.createProductType(nameRequest));
    }

    // Metodos PUT

    /**
     * Update product type default response.
     *
     * @param updateNameRequest the update product type request
     * @param productTypeId     the product type id
     * @return product type updated
     */
    /* Metodo para actualizar un tipo de producto existente por su Id */
    @PutMapping(path = "/{productTypeId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductType> updateProductType(@RequestBody NameRequest updateNameRequest,
            @PathVariable Long productTypeId) {
        return new DefaultResponse<>(productTypeService.updateProductType(updateNameRequest, productTypeId));
    }

    // Metodos DELETE

    /**
     * Delete product type by id default response.
     *
     * @param productTypeId the product type id
     * @return the product type deleted
     */
    /* Metodo para eliminar un tipo de producto existente por medio de su Id */
    @DeleteMapping(path = "/{productTypeId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductType> deleteProductTypeById(@PathVariable Long productTypeId) {
        return new DefaultResponse<>(productTypeService.deleteProductTypeById(productTypeId));
    }

}
