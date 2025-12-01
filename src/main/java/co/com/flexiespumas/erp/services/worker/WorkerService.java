package co.com.flexiespumas.erp.services.worker;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderStatus;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.exceptions.UnauthorizedException;
import co.com.flexiespumas.erp.objects.worker.ManufactOrderDetailWorkerDTO;
import co.com.flexiespumas.erp.objects.worker.Worker;
import co.com.flexiespumas.erp.request.worker.FinishMORequest;
import co.com.flexiespumas.erp.request.worker.ProcessMORequest;
import co.com.flexiespumas.erp.responses.users.ModulePermissionResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.PageResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderService;
import co.com.flexiespumas.erp.services.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class WorkerService {

    @Autowired
    private ManufactOrderService manufactOrderService;

    @Autowired
    private UtilService utilService;

    @Autowired
    private UserService userService;

    // public PageResponse findAllWorkerManufactOrder(List<Long> manufactOrderStatus,
    //                                                String createdAt, String executedAt,
    //                                                List<Long> manufactOrderType,
    //                                                String productName, Long id,
    //                                                String scheduledAt,
    //                                                int sz, int pg, String clm, String dir,
    //                                                HttpServletRequest tokenRequest) {

    //     String email = utilService.decodeEmailJwt(tokenRequest.getHeader("Authorization").split(" ")[1]);
    //     Users user = userService.findUserByEmailAndIsWorker(email);
    //     List<Long> mOTypeValidate = utilService.findWorkerPermissionsManufactOrders(user);


    //     return manufactOrderService.findAllWorkerManufactOrder(manufactOrderStatus, createdAt, executedAt,
    //             manufactOrderType, productName, id, scheduledAt, sz, pg, clm, dir, mOTypeValidate);


    // }

    // public ManufactOrderDetailWorkerDTO findWorkerManufactOrderDetailById(Long manufactOrderId, HttpServletRequest tokenRequest) {
    //     Worker worker = this.verifyWorkerAndManufactOrder(manufactOrderId, tokenRequest);
    //     manufactOrderService.findWorkerManufactOrderDetailById(worker);
    //     return manufactOrderService.fillWorkerManufactOrderDetailByManufactOrder(worker.getManufactOrder());
    // }

    public List<ManufactOrderStatus> findWorkerAllManufactOrderStatus() {
        return manufactOrderService.findAllManufactOrderStatus();
    }

    // @Transactional
    // public ManufactOrderDetailWorkerDTO startManufactOrder(Long manufactOrderId, HttpServletRequest tokenRequest) {
    //     Worker worker = this.verifyWorkerAndManufactOrder(manufactOrderId, tokenRequest);

    //     manufactOrderService.startWorkerManufactOrder(worker.getManufactOrder(), worker.getUser());
    //     return manufactOrderService.fillWorkerManufactOrderDetailByManufactOrder(worker.getManufactOrder());
    // }

    // @Transactional
    // public ManufactOrderDetailWorkerDTO pauseManufactOrder(Long manufactOrderId, ProcessMORequest processMORequest, HttpServletRequest tokenRequest) {
    //     Worker worker = this.verifyWorkerAndManufactOrder(manufactOrderId, tokenRequest);
    //     manufactOrderService.pauseWorkerManufactOrder(worker, processMORequest);
    //     return manufactOrderService.fillWorkerManufactOrderDetailByManufactOrder(worker.getManufactOrder());
    // }

    // public Worker verifyWorkerAndManufactOrder(Long manufactOrderId, HttpServletRequest tokenRequest) {
    //     String email = utilService.decodeEmailJwt(tokenRequest.getHeader("Authorization").split(" ")[1]);
    //     Users user = userService.findUserByEmailAndIsWorker(email);
    //     List<Long> mOTypeValidate = utilService.findWorkerPermissionsManufactOrders(user);
    //     ManufactOrder manufactOrder = manufactOrderService.findWorkerManufactOrderById(manufactOrderId, mOTypeValidate);

    //     Worker worker = new Worker();
    //     worker.setUser(user);
    //     worker.setManufactOrder(manufactOrder);

    //     return worker;
    // }

    // @Transactional
    // public ManufactOrderDetailWorkerDTO finishProgressManufactOrder(Long manufactOrderId, FinishMORequest finishMORequest, HttpServletRequest tokenRequest) {
    //     Worker worker = this.verifyWorkerAndManufactOrder(manufactOrderId, tokenRequest);
    //     manufactOrderService.finishProgressManufactOrder(worker, finishMORequest);
    //     return manufactOrderService.fillWorkerManufactOrderDetailByManufactOrder(worker.getManufactOrder());
    // }

    // @Transactional
    // public ManufactOrderDetailWorkerDTO cancelManufactOrder(ProcessMORequest processMORequest, Long manufactOrderId, HttpServletRequest tokenRequest) {
    //     Worker worker = this.verifyWorkerAndManufactOrder(manufactOrderId, tokenRequest);
    //     manufactOrderService.cancelWorkerManufactOrder(worker, processMORequest);
    //     return manufactOrderService.fillWorkerManufactOrderDetailByManufactOrder(worker.getManufactOrder());
    // }

    // @Transactional
    // public ManufactOrderDetailWorkerDTO createTransactionManufactOrder(Long manufactOrderId, HttpServletRequest tokenRequest) {
    //     Worker worker = this.verifyWorkerAndManufactOrder(manufactOrderId, tokenRequest);
    //     manufactOrderService.createTransactionManufactOrder(worker);
    //     return manufactOrderService.fillWorkerManufactOrderDetailByManufactOrder(worker.getManufactOrder());
    // }

    // public void verifyWorkerMethodPermission(Long manufactOrderType, Users user, String method){

    //     boolean validate = false;
    //     List<ModulePermissionResponse> permissionsList = utilService.fillPermissions(user);

    //     if (permissionsList.isEmpty()) {
    //         ErrorDetailResponse errors = new ErrorDetailResponse("S01", "Security Exception",
    //                 Collections.singletonList("Does not contain any module permissions"));
    //         throw new UnauthorizedException(new ErrorResponse(errors));
    //     } else {
    //         for (ModulePermissionResponse permissions : permissionsList) {
    //             if (permissions.getModuleName().equals("manufacture_work") && manufactOrderType == 1) {
    //                 if (permissions.getTypes().getRead()!=null && method.equals("GET") && permissions.getTypes().getRead()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getWrite()!=null && method.equals("POST") && permissions.getTypes().getWrite()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getWrite()!=null && method.equals("PUT") && permissions.getTypes().getWrite()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getWrite()!=null && method.equals("PATCH") && permissions.getTypes().getWrite()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getDelete()!=null && method.equals("DELETE") && permissions.getTypes().getDelete()) {
    //                     validate = true;
    //                 }
    //             }
    //             if (permissions.getModuleName().equals("cut_work") && manufactOrderType == 2) {
    //                 if (permissions.getTypes().getRead()!=null && method.equals("GET") && permissions.getTypes().getRead()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getWrite()!=null && method.equals("POST") && permissions.getTypes().getWrite()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getWrite()!=null && method.equals("PUT") && permissions.getTypes().getWrite()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getWrite()!=null && method.equals("PATCH") && permissions.getTypes().getWrite()) {
    //                     validate = true;
    //                 } else if (permissions.getTypes().getDelete()!=null && method.equals("DELETE") && permissions.getTypes().getDelete()) {
    //                     validate = true;
    //                 }
    //             }

    //         }
    //         if (!validate) {
    //             ErrorDetailResponse errors = new ErrorDetailResponse("S01", "Security Exception",
    //                     Collections.singletonList("Does not contain the module permissions"));
    //             throw new UnauthorizedException(new ErrorResponse(errors));
    //         }
    //     }

    // }
}
