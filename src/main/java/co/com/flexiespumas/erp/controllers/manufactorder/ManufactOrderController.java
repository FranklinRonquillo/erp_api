package co.com.flexiespumas.erp.controllers.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.objects.manufactorder.ManufactOrderDetailDTO;
import co.com.flexiespumas.erp.request.manufactorder.ManufactOrderRequest;
import co.com.flexiespumas.erp.request.worker.ProcessMORequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/manufacture-orders")
public class ManufactOrderController {

    @Autowired
    ManufactOrderService manufactOrderService;

    // Metodos GET

    /**
     * Find all manufact orders default response.
     * 
     * @param most
     * @param modt
     * @param moxd
     * @param moty
     * @param prn
     * @param sz
     * @param pg
     * @param clm
     * @param dir
     * @return the manufact orders
     */
    /* Metodo utilizado para listar todas las ordenes de produccion */
    // @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    // public DefaultResponse findAllManufactOrders(@RequestParam(required = false)
    // List<Long> most,
    // @RequestParam(required = false) String modt,
    // @RequestParam(required = false) String moxd,
    // @RequestParam(required = false) List<Long> moty,
    // @RequestParam(required = false) String prn,
    // @RequestParam int sz,
    // @RequestParam int pg,
    // @RequestParam(required = false) String clm,
    // @RequestParam(required = false) String dir) {
    // return new DefaultResponse(
    // manufactOrderService.findAllManufactOrders(most, modt, moxd, moty, prn, sz,
    // pg, clm, dir));
    // }

    /**
     * Find all manufact orders default response.
     * 
     * @return the manufact orders
     */
    /* Metodo utilizado para listar todas las ordenes de produccion */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ManufactOrder>> findAllManufactOrders() {
        return new DefaultResponse<>(manufactOrderService.findAllManufactOrders());
    }

    /**
     * Find manufact order by id default response.
     * 
     * @param manufactOrderId the manufact order id
     * @return the manufact order
     */
    /*
     * Metodo utilizado para obtener el detalle de una orden de produccion por medio
     * de su Id
     */
    @GetMapping(path = "/{manufactOrderId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ManufactOrderDetailDTO> findManufactOrderById(@PathVariable Long manufactOrderId) {
        return new DefaultResponse<>(manufactOrderService.findManufactProductsByManufactOrderId(manufactOrderId));
    }

    /**
     * Check feasibility order default response.
     * 
     * @param motpid
     * @param fodid
     * @param exec
     * @return
     */
    /* Metodo utilizado para verificar la feasibilidad de una orden de produccion */
    // @GetMapping(path = "/check-feasibility", produces = {
    // MediaType.APPLICATION_JSON_VALUE })
    // public DefaultResponse checkFeasibilityOrder(@RequestParam Long motpid,
    // @RequestParam Long fodid,
    // @RequestParam int exec) {
    // return new DefaultResponse(manufactOrderService.checkFeasibilityOrder(motpid,
    // fodid, exec));
    // }

    /**
     * Check feasibility order default response.
     * 
     * @param manufactOrderId the manufact order id
     * @return
     */
    /* Metodo utilizado para verificar la feasibilidad de una orden de produccion */
    // @GetMapping(path = "/{manufactOrderId}/check-feasibility", produces = {
    // MediaType.APPLICATION_JSON_VALUE })
    // public DefaultResponse checkFeasibilityOrder(@PathVariable Long
    // manufactOrderId) {
    // return new
    // DefaultResponse(manufactOrderService.checkFeasibilityOrderById(manufactOrderId));
    // }

    // Metodos POST

    /**
     * Create manufact order default response.
     * 
     * @param manufactOrderRequest the manufact order info request
     * @return the manufact order created
     */
    /* Metodo para registrar una nueva orden de produccion */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ManufactOrderDetailDTO> createManufactOrder(@Valid @RequestBody ManufactOrderRequest manufactOrderRequest) {
        return new DefaultResponse<>(manufactOrderService.createManufactOrder(manufactOrderRequest));
    }

    /**
     * Process manufact order default response.
     * 
     * @param manufactOrderId the manufact order id
     * @param tokenRequest    the token request
     * @return the manufact order created
     */
    /* Metodo para ejecutar una orden de produccion */
    @PostMapping(path = "/{manufactOrderId}/schedule", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ManufactOrderDetailDTO> processManufactOrder(@PathVariable Long manufactOrderId, HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(manufactOrderService.processManufactOrder(manufactOrderId, tokenRequest));
    }

    /**
     * Cancel manufact order default response.
     * 
     * @param processMORequest the process mo request
     * @param manufactOrderId  the manufact order id
     * @param tokenRequest     the token request
     * @return the manufact order created
     */
    /* Metodo para cancelar una orden de produccion */
    @PostMapping(path = "/{manufactOrderId}/cancel", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ManufactOrderDetailDTO> cancelManufactOrder(@Valid @RequestBody ProcessMORequest processMORequest,
            @PathVariable Long manufactOrderId, HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(
                manufactOrderService.cancelManufactOrder(processMORequest, manufactOrderId, tokenRequest));
    }

    // Metodos PUT

    /**
     * Update manufact order default response.
     * 
     * @param manufactOrderRequest the manufact order info request
     * @param manufactOrderId      the manufact order id
     * @return the manufact order updated
     */
    /* Metodo para actualizar una orden de produccion existente por su Id */
    @PutMapping(path = "/{manufactOrderId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ManufactOrder> updateManufactOrder(@Valid @RequestBody ManufactOrderRequest manufactOrderRequest,
            @PathVariable Long manufactOrderId) {
        return new DefaultResponse<>(manufactOrderService.updateManufactOrder(manufactOrderRequest, manufactOrderId));
    }

    // Metodos DELETE

    // @DeleteMapping(path = "/{}", produces = { MediaType.APPLICATION_JSON_VALUE })
    // public DefaultResponse delete() {
    //     return new DefaultResponse();
    // }

}
