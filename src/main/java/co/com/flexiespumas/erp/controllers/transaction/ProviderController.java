package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.Provider;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.ProviderService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    @Autowired
    ProviderService providerService;

    // Metodos GET

    /**
     * Find all active providers default response.
     *
     * @return
     */
    /* Metodo utilizado para listar todos los proveedores activos existentes */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Provider>> findAllProviders() {
        return new DefaultResponse<>(providerService.findAllActiveProviders());
    }

    /**
     * Find provider by id default response.
     *
     * @param providerId the provider id
     * @return
     */
    /*
     * Metodo utilizado para obtener el detalle de un proveedor por medio de su Id
     */
    @GetMapping(path = "/{providerId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Provider> findProviderById(@PathVariable Long providerId) {
        return new DefaultResponse<>(providerService.findProviderById(providerId));
    }

    // Metodos POST

    /**
     * Create provider default response.
     *
     * @param nameRequest the provider info request
     * @return
     */
    /* Metodo para registrar un nuevo proveedor */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Provider> createProvider(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(providerService.createProvider(nameRequest));
    }

    // Metodos PUT

    /**
     * Update provider default response.
     *
     * @param updateNameRequest the update provider request
     * @param providerId        the provider id
     * @return
     */
    /* Metodo para actualizar un proveedor existente por su Id */
    @PutMapping(path = "/{providerId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Provider> updateProvider(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long providerId) {
        return new DefaultResponse<>(providerService.updateProvider(updateNameRequest, providerId));
    }

    // Metodos DELETE

    /**
     * Delete provider by id default response.
     *
     * @param providerId the provider id
     * @return
     */
    /* Metodo para eliminar un proveedor existente por medio de su Id */
    @DeleteMapping(path = "/{providerId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Provider> deleteProviderById(@PathVariable Long providerId) {
        return new DefaultResponse<>(providerService.deleteProviderById(providerId));
    }

}
