package co.com.flexiespumas.erp.controllers.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.InventoryAffection;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.manufactorder.InventoryAffectionService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory-affections")
public class InventoryAffectionController {

    @Autowired
    InventoryAffectionService inventoryAffectionService;

    // Metodos GET

    /**
     * Find all inventory affections default response.
     *
     * @return inventory affection list
     */
    /* Metodo utilizado para listar todos las afecciones de inventario */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<InventoryAffection>> findAllInventoryAffections() {
        return new DefaultResponse<>(inventoryAffectionService.findAllInventoryAffections());
    }

    /**
     * Find inventory affection by id default response.
     *
     * @param inventoryAffectionId the inventory affection id
     * @return inventory affection detail
     */
    /*
     * Metodo utilizado para obtener el detalle de una afeccion de inventario por
     * medio de su Id
     */
    @GetMapping(path = "/{inventoryAffectionId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<InventoryAffection> findInventoryAffectionById(@PathVariable Long inventoryAffectionId) {
        return new DefaultResponse<>(inventoryAffectionService.findInventoryAffectionById(inventoryAffectionId));
    }

    // Metodos POST

    /**
     * Create inventory affection default response.
     *
     * @param nameRequest the inventory affection info request
     * @return inventory affection created
     */
    /* Metodo para registrar un nuevo afeccion de inventario */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<InventoryAffection> createInventoryAffection(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(inventoryAffectionService.createInventoryAffection(nameRequest));
    }

    // Metodos PUT

    /**
     * Update inventory affection default response.
     *
     * @param nameRequest the inventory affection info request
     * @param inventoryAffectionId the inventory affection id
     * @return inventory affection updated
     */
    /* Metodo para actualizar un afeccion de inventario existente por su Id */
    @PutMapping(path = "/{inventoryAffectionId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<InventoryAffection> updateInventoryAffection(@Valid @RequestBody NameRequest nameRequest,
            @PathVariable Long inventoryAffectionId) {
        return new DefaultResponse<>(
                inventoryAffectionService.updateInventoryAffection(nameRequest, inventoryAffectionId));
    }

    // Metodos DELETE

    /**
     * Delete inventory affection by id default response.
     *
     * @param inventoryAffectionId the inventory affection id
     * @return the inventory affection deleted
     */
    /* Metodo para eliminar una afeccion de inventario existente por medio de su Id */
    @DeleteMapping(path = "/{inventoryAffectionId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<InventoryAffection> deleteInventoryAffectionById(@PathVariable Long inventoryAffectionId) {
        return new DefaultResponse<>(inventoryAffectionService.deleteInventoryAffectionById(inventoryAffectionId));
    }

}
