package co.com.flexiespumas.erp.controllers.manufactorder;

import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderScheduleTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/manufacture-order-schedule-types")
public class ManufactOrderScheduleTypeController {

    @Autowired
    ManufactOrderScheduleTypeService manufactOrderScheduleTypeService;

    //Metodos GET

    /*Metodo utilizado para */
    @GetMapping(path = "", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse findAllManufactOrderScheduleTypes() {
        return new DefaultResponse(manufactOrderScheduleTypeService.findAllManufactOrderScheduleTypes());
    }

    /*Metodo utilizado para */
    @GetMapping(path = "/{scheduleTypeId}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse findManufactOrderScheduleTypeById(@PathVariable Long scheduleTypeId) {
        return new DefaultResponse(manufactOrderScheduleTypeService.findManufactOrderScheduleTypeById(scheduleTypeId));
    }

    //Metodos POST

    /*Metodo utilizado para */
    @PostMapping(path = "", consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse createManufactOrderScheduleType(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse(manufactOrderScheduleTypeService.createManufactOrderScheduleType(nameRequest));
    }

    //Metodos PUT

    /*Metodo utilizado para */
    @PutMapping(path = "/{scheduleTypeId}", consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse updateManufactOrderScheduleType(@Valid @RequestBody NameRequest nameRequest, @PathVariable Long scheduleTypeId) {
        return new DefaultResponse(manufactOrderScheduleTypeService.updateManufactOrderScheduleType(nameRequest, scheduleTypeId));
    }

    //Metodos DELETE

    /*Metodo utilizado para */
    @DeleteMapping(path = "/{scheduleTypeId}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse deleteManufactOrderScheduleType(@PathVariable Long scheduleTypeId) {
        return new DefaultResponse(manufactOrderScheduleTypeService.deleteManufactOrderScheduleType(scheduleTypeId));
    }


}
