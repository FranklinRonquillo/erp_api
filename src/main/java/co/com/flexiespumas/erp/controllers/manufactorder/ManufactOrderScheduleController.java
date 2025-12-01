package co.com.flexiespumas.erp.controllers.manufactorder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.flexiespumas.erp.request.manufactorder.ManufactOrderScheduleRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderScheduleService;

@RestController
@RequestMapping("/manufacture-order-schedules")
public class ManufactOrderScheduleController {

    @Autowired
    private ManufactOrderScheduleService manufactOrderScheduleService;

    // Metodos GET

    /**
     * find all manufacture order schedules in the database
     *
     * @return
     */
    /* Metodo utilizado para obtener todos los ProductStatus de la base de datos */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse findAllManufactOrderSchedules() {
        return new DefaultResponse(manufactOrderScheduleService.findAllManufactOrderSchedules());
    }

    /**
     * find a ProductStatus in the database
     *
     * @param manufactOrderProdStatusId
     * @return
     */
    /* Metodo utilizado para obtener un  de la base de datos */
    @GetMapping(path = "/{manufactOrderScheduleId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse findManufactOrderScheduleById(@PathVariable Long manufactOrderScheduleId) {
        return new DefaultResponse(manufactOrderScheduleService.findManufactOrderScheduleById(manufactOrderScheduleId));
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
    public DefaultResponse createManufactOrderSchedule(
            @RequestBody ManufactOrderScheduleRequest manufactOrderScheduleRequest) {
        return new DefaultResponse(
                manufactOrderScheduleService.createManufactOrderScheduleService(manufactOrderScheduleRequest));
    }

    // Metodos PUT

    /**
     * update a ProductStatus in the database
     * 
     * @param nameRequest
     * @param manufactOrderProdStatusId
     * @return
     */
    /* Metodo utilizado para actualizar un ProductStatus en la base de datos */
    @PutMapping(path = "/{manufactOrderScheduleId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
            public DefaultResponse updateManufactOrderSchedule(@RequestBody ManufactOrderScheduleRequest manufactOrderScheduleRequest,
            @PathVariable Long manufactOrderScheduleId) {
        return new DefaultResponse(manufactOrderScheduleService.updateManufactOrderSchedule(manufactOrderScheduleRequest, manufactOrderScheduleId));
    }
}
