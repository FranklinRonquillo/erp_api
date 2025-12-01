package co.com.flexiespumas.erp.controllers.manufactorder;

import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderStatusService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/manufacture-order-status")
public class ManufactOrderStatusController {

    @Autowired
    ManufactOrderStatusService manufactOrderStatusService;

    //Metodos GET

    /*Metodo utilizado para */
    @GetMapping(path = "", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse findAllManufactOrderStatus(){
        return new DefaultResponse(manufactOrderStatusService.findAllManufactOrderStatus());
    }

    /*Metodo utilizado para */
    @GetMapping(path = "/{manufactOrderStatusId}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse findManufactOrderStatusById(@PathVariable Long manufactOrderStatusId){
        return new DefaultResponse(manufactOrderStatusService.findManufactOrderStatusById(manufactOrderStatusId));
    }

    //Metodos POST

    /*Metodo utilizado para */
    @PostMapping(path = "", consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse createManufactOrderStatus(@Valid @RequestBody NameRequest nameRequest){
        return new DefaultResponse(manufactOrderStatusService.createManufactOrderStatus(nameRequest));
    }

    //Metodos PUT

    /*Metodo utilizado para */
    @PutMapping(path = "/{manufactOrderStatusId}", consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse updateManufactOrderStatus(@Valid @RequestBody NameRequest nameRequest, @PathVariable Long manufactOrderStatusId){
        return new DefaultResponse(manufactOrderStatusService.updateManufactOrderStatus(nameRequest, manufactOrderStatusId));
    }

    //Metodos DELETE

    /*Metodo utilizado para */
    @DeleteMapping(path = "/{manufactOrderStatusId}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultResponse deleteManufactOrderStatusById(@PathVariable Long manufactOrderStatusId){
        return new DefaultResponse(manufactOrderStatusService.deleteManufactOrderStatusById(manufactOrderStatusId));
    }



}
