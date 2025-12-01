package co.com.flexiespumas.erp.controllers.product;

import co.com.flexiespumas.erp.entities.product.Brand;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import co.com.flexiespumas.erp.services.inventory.BrandService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/brands")
public class BrandController {

    @Autowired
    BrandService brandService;

    // Metodos GET

    /**
     * Find all active brands default response.
     *
     * @return the active brands
     */
    /* Metodo utilizado para listar todos las brands activas existentes */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Brand>> findAllActiveBrands() {
        return new DefaultResponse<>(brandService.findAllActiveBrands());
    }

    /**
     * Find brand by id default response.
     *
     * @param brandId the brand id
     * @return the brand by id
     */
    /* Metodo utilizado para obtener el brand por medio de su Id */
    @GetMapping(path = "/{brandId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Brand> findBrandById(@PathVariable Long brandId) {
        return new DefaultResponse<>(brandService.findBrandById(brandId));
    }

    /**
     * Verify using brand default response.
     *
     * @param brandId the brand id
     * @return status
     */
    /* Metodo para verificar si el brand se encuentra en uso */
    @GetMapping(path = "/{brandId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<SuccessResponse> verifyUsingBrand(@PathVariable Long brandId) {
        return new DefaultResponse<>(brandService.verifyUsingBrand(brandId));
    }

    /**
     * Find brand by name default response.
     *
     * @param name
     * @return
     */
    /* Metodo utilizado para obtener el brand por medio de su nombre */
    // @GetMapping(path = "/getByName")
    // public DefaultResponse findBrandByName(@RequestParam String name){
    // return new DefaultResponse(brandService.findBrandByName(name));
    // }

    // Metodos POST

    /**
     * Create brand default response.
     *
     * @param nameRequest the brand info request
     * @return brand created
     */
    /* Metodo para registrar un nuevo brand */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Brand> createBrand(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(brandService.createBrand(nameRequest));
    }

    // Metodos PUT

    /**
     * Update brand default response.
     *
     * @param updateNameRequest the update brand request
     * @param brandId           the brand id
     * @return brand updated
     */
    /* Metodo para actualizar un brand existente por su Id */
    @PutMapping(path = "/{brandId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Brand> updateBrand(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long brandId) {
        return new DefaultResponse<>(brandService.updateBrand(updateNameRequest, brandId));
    }

    // Metodos DELETE

    /**
     * Delete brand by id default response.
     *
     * @param brandId the brand id
     * @return the brand deleted
     */
    /* Metodo para eliminar un brand existente por medio de su Id */
    @DeleteMapping(path = "/{brandId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Brand> deleteBrandById(@PathVariable Long brandId) {
        return new DefaultResponse<>(brandService.deleteBrandById(brandId));
    }
}
