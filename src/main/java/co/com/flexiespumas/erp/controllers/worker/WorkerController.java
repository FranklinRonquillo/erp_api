// package co.com.flexiespumas.erp.controllers.worker;

// import co.com.flexiespumas.erp.request.worker.FinishMORequest;
// import co.com.flexiespumas.erp.request.worker.ProcessMORequest;
// import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
// import co.com.flexiespumas.erp.services.worker.WorkerService;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.validation.Valid;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.MediaType;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/workers")
// public class WorkerController {

// @Autowired
// private WorkerService workerService;

// //Metodos GET

// /*Metodo utilizado para */
// @GetMapping(path = "", produces = {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse findAllWorkerManufactOrder(@RequestParam(required =
// false) List<Long> most,
// @RequestParam(required = false) String modt,
// @RequestParam(required = false) String moxd,
// @RequestParam(required = false)List<Long> moty,
// @RequestParam(required = false) String prn,
// @RequestParam(required = false) Long id,
// @RequestParam(required = false) String scdt,
// @RequestParam int sz,
// @RequestParam int pg,
// @RequestParam(required = false) String clm,
// @RequestParam(required = false) String dir,
// HttpServletRequest tokenRequest){
// return new DefaultResponse(workerService.findAllWorkerManufactOrder(most,
// modt, moxd, moty, prn, id, scdt, sz, pg, clm, dir,tokenRequest));
// }

// /*Metodo utilizado para */
// @GetMapping(path = "/{manufactOrderId}", produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse findWorkerManufactOrderDetailById(@PathVariable Long
// manufactOrderId, HttpServletRequest tokenRequest){
// return new
// DefaultResponse(workerService.findWorkerManufactOrderDetailById(manufactOrderId,
// tokenRequest));
// }

// /*Metodo utilizado para */
// @GetMapping(path = "/manufacture-order-status", produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse findWorkerAllManufactOrderStatus(){
// return new DefaultResponse(workerService.findWorkerAllManufactOrderStatus());
// }

// //Metodos POST

// /*Metodo utilizado para */
// @PostMapping(path = "/{manufactOrderId}/start", produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse startManufactOrder(@PathVariable Long manufactOrderId,
// HttpServletRequest tokenRequest){
// return new DefaultResponse(workerService.startManufactOrder(manufactOrderId,
// tokenRequest));
// }

// /*Metodo utilizado para */
// @PostMapping(path = "/{manufactOrderId}/pause", consumes =
// {MediaType.APPLICATION_JSON_VALUE}, produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse pauseManufactOrder(@Valid @RequestBody
// ProcessMORequest processMORequest,
// @PathVariable Long manufactOrderId,
// HttpServletRequest tokenRequest){
// return new DefaultResponse(workerService.pauseManufactOrder(manufactOrderId,
// processMORequest, tokenRequest));
// }

// /*Metodo utilizado para */
// @PostMapping(path = "/{manufactOrderId}/finish", consumes =
// {MediaType.APPLICATION_JSON_VALUE}, produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse finishProgressManufactOrder(@Valid @RequestBody
// FinishMORequest finishMORequest,
// @PathVariable Long manufactOrderId,
// HttpServletRequest tokenRequest){
// return new
// DefaultResponse(workerService.finishProgressManufactOrder(manufactOrderId,
// finishMORequest, tokenRequest));
// }

// /*Metodo utilizado para */
// @PostMapping(path = "/{manufactOrderId}/cancel", consumes =
// {MediaType.APPLICATION_JSON_VALUE}, produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse cancelManufactOrder(@Valid @RequestBody
// ProcessMORequest processMORequest, @PathVariable Long manufactOrderId,
// HttpServletRequest tokenRequest){
// return new
// DefaultResponse(workerService.cancelManufactOrder(processMORequest,
// manufactOrderId, tokenRequest));
// }

// /*Metodo utilizado para */
// @PostMapping(path = "/{manufactOrderId}/create-transactions", produces =
// {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse createTransactionManufactOrder(@PathVariable Long
// manufactOrderId, HttpServletRequest tokenRequest){
// return new
// DefaultResponse(workerService.createTransactionManufactOrder(manufactOrderId,
// tokenRequest));
// }

// //Metodos PUT
//
// /*Metodo utilizado para */
// @PutMapping(path = "/{}", consumes = {MediaType.APPLICATION_JSON_VALUE},
// produces = {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse update(){
// return new DefaultResponse();
// }
//
// //Metodos DELETE
//
// /*Metodo utilizado para */
// @DeleteMapping(path = "/{}", produces = {MediaType.APPLICATION_JSON_VALUE})
// public DefaultResponse delete(){
// return new DefaultResponse();
// }

// }
