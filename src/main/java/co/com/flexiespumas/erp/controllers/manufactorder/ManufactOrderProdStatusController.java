package co.com.flexiespumas.erp.controllers.manufactorder;

import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderProdStatusService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/manufacture-order-product-status")
public class ManufactOrderProdStatusController {

    @Autowired
    ManufactOrderProdStatusService manufactOrderProdStatusService;

    //Metodos GET

    /**
     * find all ProductStatus in the database
     * 
     * @return
     */
    /* Metodo utilizado para obtener todos los ProductStatus de la base de datos */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse findAllManufactOrderProdStatus() {
        return new DefaultResponse(manufactOrderProdStatusService.findAllManufactOrderProdStatus());
    }

    /**
     * find a ProductStatus in the database
     * 
     * @param manufactOrderProdStatusId
     * @return
     */
    /* Metodo utilizado para obtener un ProductStatus de la base de datos */
    @GetMapping(path = "/{manufactOrderProdStatusId}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse findManufactOrderProdStatusById(@PathVariable Long manufactOrderProdStatusId){
        return new DefaultResponse(manufactOrderProdStatusService.findManufactOrderProdStatusById(manufactOrderProdStatusId));
    }

    // Metodos POST

    /**
     * create a ProductStatus in the database
     * 
     * @param nameRequest
     * @return
     */
    /* Metodo utilizado para crear un ProductStatus en la base de datos */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse createManufactOrderProdStatus(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse(manufactOrderProdStatusService.createManufactOrderProdStatus(nameRequest));
    }

    // Metodos PUT

    /**
     * update a ProductStatus in the database
     * @param nameRequest
     * @param manufactOrderProdStatusId
     * @return
     */
    /* Metodo utilizado para actualizar un ProductStatus en la base de datos */
    @PutMapping(path = "/{manufactOrderProdStatusId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse updateManufactOrderProdStatus(@Valid @RequestBody NameRequest nameRequest,
            @PathVariable Long manufactOrderProdStatusId) {
        return new DefaultResponse(manufactOrderProdStatusService.updateManufactOrderProdStatus(nameRequest, manufactOrderProdStatusId));
    }

    // Metodos DELETE

    /**
     * delete a ProductStatus in the database
     * @param manufactOrderProdStatusId
     * @return
     */
    /* Metodo utilizado para eliminar un ProductStatus de la base de datos */
    @DeleteMapping(path = "/{manufactOrderProdStatusId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse deleteManufactOrderProdStatusById(@PathVariable Long manufactOrderProdStatusId) {
        return new DefaultResponse(manufactOrderProdStatusService.deleteManufactOrderProdStatusById(manufactOrderProdStatusId));
    }
}
