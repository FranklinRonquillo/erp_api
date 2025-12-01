package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.*;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.objects.DateUtil;
import co.com.flexiespumas.erp.objects.manufactorder.*;
import co.com.flexiespumas.erp.objects.worker.ManufactOrderDetailWorkerDTO;
import co.com.flexiespumas.erp.objects.worker.Worker;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderRepository;
import co.com.flexiespumas.erp.request.manufactorder.ManufactOrderRequest;
import co.com.flexiespumas.erp.request.worker.FinishMORequest;
import co.com.flexiespumas.erp.request.worker.ProcessMORequest;
import co.com.flexiespumas.erp.request.worker.ResultProductRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.PageResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.transaction.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ManufactOrderService {

    @Autowired
    ManufactOrderRepository manufactOrderRepository;

    @Autowired
    ManufactOrderStatusService manufactOrderStatusService;

    @Autowired
    ManufactOrderScheduleService manufactOrderScheduleService;

    @Autowired
    InventoryAffectionService inventoryAffectionService;

    @Autowired
    ManufactOrderProductService manufactOrderProductService;

    @Autowired
    UtilService utilService;

    @Autowired
    TransactionService transactionService;

    @Autowired
    private ManufactOrderTransitionService manufactOrderTransitionService;

    @Transactional
    public void checkFeasibilityOrder(ManufactOrder manufactOrder) {

        // Estructuras auxiliares
        HashMap<Long, Double> verifyProd = new HashMap<>();

        // Cargar productos de la orden directamente
        List<ManufactOrderProduct> manufactOrderProductList = manufactOrderProductService.fillManufactOrderProducts(
                manufactOrder,
                verifyProd);

        // Verificar disponibilidad de productos y actualizar estatus
        if (!manufactOrderProductList.isEmpty()) {
            for (ManufactOrderProduct manufact : manufactOrderProductList) {
                ManufactOrderProdStatus manufactOrderProdStatus = this.verifyAvailability(manufact, verifyProd);

                manufact.setManufactOrderProdStatus(manufactOrderProdStatus);
            }

        }
    }

    @Transactional
    private ManufactOrderDetailDTO fillManufactOrderDetailDTO(
            ManufactOrder manufactOrder,
            List<ManufactOrderProduct> manufactOrderProductList) {

        ManufactOrderDetailDTO manufactOrderDTO = new ManufactOrderDetailDTO(manufactOrder);

        if (manufactOrderProductList != null && !manufactOrderProductList.isEmpty()) {
            List<ManufactOrderProductDTO> ingredientList = new ArrayList<>();
            for (ManufactOrderProduct ing : manufactOrderProductList) {
                ingredientList.add(new ManufactOrderProductDTO(ing));
            }
            manufactOrderDTO.setIngredients(ingredientList);
        }

        return manufactOrderDTO;
    }

    public List<ManufactOrder> findAllManufactOrders() {
        return manufactOrderRepository.findAll();
    }

    public ManufactOrder updateManufactOrder(ManufactOrderRequest manufactOrderRequest, Long manufactOrderId) {
        ManufactOrder manufactOrder = this.findManufactOrderById(manufactOrderId);
        if (manufactOrder.getManufactOrderStatus().getId() == 1) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO01", "Request exception",
                    Collections
                            .singletonList("The manufactureOrder cannot be updated because it is in Executed status"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        if (manufactOrderRequest.getInventoryAffectionId() != null) {
            InventoryAffection inventoryAffection = inventoryAffectionService
                    .findInventoryAffectionById(manufactOrderRequest.getInventoryAffectionId());
            if (inventoryAffection.getId() == 1) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO04", "Request exception",
                        Collections.singletonList(
                                "The inventoryAffection cannot be updated because it is already active"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            if (inventoryAffection.getId() == 2) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO05", "Request exception",
                        Collections.singletonList(
                                "The inventoryAffection cannot be updated because it is already inactive"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            manufactOrder.setInventoryAffection(inventoryAffection);
        }

        if (manufactOrderRequest.getFrecuency() != null) {
            if (LocalDateTime.now()
                    .isAfter(manufactOrderRequest.getFrecuency().getStartDate().atStartOfDay().plusDays(1))) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO06", "Request exception",
                        Collections.singletonList("The startDate " + manufactOrderRequest.getFrecuency().getStartDate()
                                + " is not valid date, please verify"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            if (manufactOrderRequest.getFrecuency().getEndDate() != null) {
                if (manufactOrderRequest.getFrecuency().getStartDate().atStartOfDay().plusDays(1)
                        .isAfter(manufactOrderRequest.getFrecuency().getEndDate().atStartOfDay().plusDays(1))) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO07", "Request exception",
                            Collections
                                    .singletonList("The endDate " + manufactOrderRequest.getFrecuency().getStartDate()
                                            + " cannot be less than the initial one, please verify"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
            }
            ManufactOrderSchedule manufactOrderSchedule = manufactOrderScheduleService
                    .createManufactOrderScheduleServiceFromRequest(
                            manufactOrderRequest.getFrecuency().getStartDate(),
                            manufactOrderRequest.getFrecuency().getEndDate(),
                            manufactOrderRequest.getFrecuency().getScheduleTypeId());
            manufactOrder.setManufactOrderSchedule(manufactOrderSchedule);
        }

        manufactOrderRepository.save(manufactOrder);
        return manufactOrder;
    }

    /*
     * Este metodo realiza la respectiva validacion de la disponibilidad del
     * producto en el response de manufactOrderProducts
     */
    @Transactional
    public ManufactOrderProdStatus verifyAvailability(
            ManufactOrderProduct manufact,
            HashMap<Long, Double> verifyProd) {

        ManufactOrderProdStatus manufactOrderProdStatus;

        if (manufact.getId() != null) {
            // Validar con la cantidad del producto en base de datos
            if ((manufact.getQuantity() + manufact.getProduct().getMinStock()) <= manufact.getProduct().getQuantity()) {
                manufactOrderProdStatus = manufactOrderProductService.findManufactOrderStatusById(1L); // Disponible
            } else {
                manufactOrderProdStatus = manufactOrderProductService.findManufactOrderStatusById(5L); // No disponible
            }
        } else {
            // Validar con la cantidad calculada en memoria (verifyProd)
            double available = verifyProd.getOrDefault(manufact.getProduct().getId(), 0.0);
            if ((available + manufact.getProduct().getMinStock()) <= manufact.getProduct().getQuantity()) {
                manufactOrderProdStatus = manufactOrderProductService.findManufactOrderStatusById(1L); // Disponible
            } else {
                manufactOrderProdStatus = manufactOrderProductService.findManufactOrderStatusById(5L); // No disponible
            }
        }

        return manufactOrderProdStatus;
    }

    public Long verifyExistFormulaProductByFormulaIdAndProductId(Long productId) {
        return manufactOrderRepository.verifyExistFormulaManufacturedProductProductId(productId);
    }

    @Transactional
    public ManufactOrderDetailDTO createManufactOrder(ManufactOrderRequest manufactOrderRequest) {

        ManufactOrder manufactOrder = new ManufactOrder();
        // Status inicial: pendiente
        ManufactOrderStatus manufactOrderStatus = manufactOrderStatusService.findManufactOrderStatusById(5L);
        manufactOrder.setManufactOrderStatus(manufactOrderStatus);

        // Verificación de frecuencia programada
        if (manufactOrderRequest.getFrecuency() != null) {
            if (LocalDateTime.now()
                    .isAfter(manufactOrderRequest.getFrecuency().getStartDate().atStartOfDay().plusDays(1))) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO04", "Request exception",
                        Collections.singletonList("The startDate " + manufactOrderRequest.getFrecuency().getStartDate()
                                + " is not valid date, please verify"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            if (manufactOrderRequest.getFrecuency().getEndDate() != null) {
                if (manufactOrderRequest.getFrecuency().getStartDate().atStartOfDay().plusDays(1)
                        .isAfter(manufactOrderRequest.getFrecuency().getEndDate().atStartOfDay().plusDays(1))) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO05", "Request exception",
                            Collections
                                    .singletonList("The endDate " + manufactOrderRequest.getFrecuency().getStartDate()
                                            + " cannot be less than the initial one, please verify"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
            }
            ManufactOrderSchedule manufactOrderSchedule = manufactOrderScheduleService
                    .createManufactOrderScheduleServiceFromRequest(
                            manufactOrderRequest.getFrecuency().getStartDate(),
                            manufactOrderRequest.getFrecuency().getEndDate(),
                            manufactOrderRequest.getFrecuency().getScheduleTypeId());
            manufactOrder.setManufactOrderSchedule(manufactOrderSchedule);
        }

        // Verificación de afectación de inventario
        if (manufactOrderRequest.getInventoryAffectionId() != null) {
            InventoryAffection inventoryAffection = inventoryAffectionService
                    .findInventoryAffectionById(manufactOrderRequest.getInventoryAffectionId());
            manufactOrder.setInventoryAffection(inventoryAffection);
        }

        // Guardar orden
        manufactOrderRepository.save(manufactOrder);

        // Si tiene parentOrder (orden en cadena)
        if (manufactOrderRequest.getParentOrder() != null) {
            ManufactOrder manufactOrderParent = this
                    .findManufactOrderById(manufactOrderRequest.getParentOrder().getManufactOrderParentId());
            manufactOrder.setParent(manufactOrderParent);
            manufactOrderProductService.updateManufacturedFrom(
                    manufactOrder,
                    manufactOrderRequest.getParentOrder().getManufactOrderProductId());
        }

        manufactOrderRepository.save(manufactOrder);

        // Generar lista de productos directamente
        HashMap<Long, Double> verifyProd = new HashMap<>();
        List<ManufactOrderProduct> manufactOrderProductList = manufactOrderProductService
                .fillManufactOrderProducts(manufactOrder, verifyProd);

        // Actualizar status de cada producto
        if (!manufactOrderProductList.isEmpty()) {
            for (ManufactOrderProduct manufact : manufactOrderProductList) {
                ManufactOrderProdStatus manufactOrderProdStatus = this.verifyAvailability(manufact, verifyProd);
                manufact.setManufactOrderProdStatus(manufactOrderProdStatus);
            }
            manufactOrderProductService.aggregateAllManufactOrderProducts(manufactOrderProductList);
        }

        // Construir respuesta
        ManufactOrderDetailDTO manufactOrderResponse = this.fillManufactOrderDetailDTO(
                manufactOrder,
                manufactOrderProductList);

        return manufactOrderResponse;
    }

    /*
     * Verifica que el producto hijo coincida con el producto padre
     * y que cumpla con la cantidad requerida
     */
    public void verifyChainOrderCompliance(
            ManufactOrder manufactOrder,
            ManufactOrderProduct mOProductParent) {

        boolean validateQuantityChain = false;
        boolean validateProductChain = false;

        Double quantityNeed = mOProductParent.getQuantity()
                - (mOProductParent.getProduct().getQuantity() - mOProductParent.getProduct().getMinStock());

        // Buscar si dentro de los productos de la orden existe el mismo producto que el
        // del padre
        for (ManufactOrderProduct orderProd : manufactOrderProductService
                .findAllManufactProductsByManufactureOrder(manufactOrder)) {
            if (orderProd.getProduct().getId().equals(mOProductParent.getProduct().getId())) {
                validateProductChain = true;

                // Validar cantidad
                if (mOProductParent.getQuantity() >= quantityNeed) {
                    validateQuantityChain = true;
                }
                break;
            }
        }

        if (!validateProductChain) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO07", "Request exception",
                    Collections.singletonList("The chain order does not correspond to the parent product"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        if (!validateQuantityChain) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO08", "Request exception",
                    Collections.singletonList(
                            "The quantity to be produced in the chain order does not meet the quantity of product needed"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
    }

    public PageResponse findAllManufactOrders(List<Long> manufactOrderStatus,
            String createdAt, String executedAt,
            List<Long> manufactOrderType,
            String productName,
            int sz, int pg, String clm, String dir) {

        /*
         * Se envia para paginacion la pagina a buscar PG y el tamaño de la pagina SZ
         */
        Pageable page = PageRequest.of(pg, sz);
        if (clm != null && dir != null) {
            String columName = utilService.replaceColumnNameForManufactOrderTable(clm);
            Sort sort = utilService.replaceDirectionSort(columName, dir);
            page = PageRequest.of(pg, sz, sort);
        }

        /* Aqui se separan la fecha de createdAt para obtener el rango */
        DateUtil dateCreatedUtil = new DateUtil();
        int validCreateAt = 0;
        if (createdAt != null) {
            validCreateAt = 1;
            dateCreatedUtil = utilService.getDatesFromString(createdAt);
        }

        /* Aqui se separan la fecha de executedAt para obtener el rango */
        DateUtil dateExecutedUtil = new DateUtil();
        int validExecutedAt = 0;
        if (executedAt != null) {
            validExecutedAt = 1;
            dateExecutedUtil = utilService.getDatesFromString(executedAt);
        }

        /*
         * Se validan los campos para los filtros
         */
        int manufactOrderStatusSize = (manufactOrderStatus == null ? 0 : manufactOrderStatus.size());
        int manufactOrderTypeSize = (manufactOrderType == null ? 0 : manufactOrderType.size());

        Page<ManufactOrder> manufactOrders = manufactOrderRepository.findAllManufactOrdersWithPaginationFilters(
                manufactOrderStatusSize,
                manufactOrderStatus,
                validCreateAt, dateCreatedUtil.getInitDate(), dateCreatedUtil.getEndDate(),
                validExecutedAt, dateExecutedUtil.getInitDate(), dateExecutedUtil.getEndDate(),
                manufactOrderTypeSize, manufactOrderType,
                productName,
                page);

        List<ManufactOrderDetailDTO> manufactOrderResponses = new ArrayList<>();
        if (!manufactOrders.isEmpty()) {
            for (ManufactOrder order : manufactOrders) {
                manufactOrderResponses.add(this.fillManufactOrderDetailByManufactOrder(order));
            }
        }
        return this.fillPageManufactOrderResponse(manufactOrders, manufactOrderResponses);
    }

    private PageResponse fillPageManufactOrderResponse(Page<ManufactOrder> manufactOrders,
            Object manufactOrderResponses) {
        PageResponse pageResponse = new PageResponse();
        pageResponse.setContent(manufactOrderResponses);
        pageResponse.setPageable(manufactOrders.getPageable());
        pageResponse.setLast(manufactOrders.isLast());
        pageResponse.setTotalPages(manufactOrders.getTotalPages());
        pageResponse.setTotalElements(manufactOrders.getTotalElements());
        pageResponse.setSize(manufactOrders.getSize());
        pageResponse.setNumber(manufactOrders.getNumber());
        pageResponse.setSort(manufactOrders.getSort());
        pageResponse.setFirst(manufactOrders.isFirst());
        pageResponse.setNumberOfElements(manufactOrders.getNumberOfElements());
        pageResponse.setEmpty(manufactOrders.isEmpty());
        return pageResponse;
    }

    public ManufactOrderDetailDTO fillManufactOrderDetailByManufactOrder(ManufactOrder manufactOrder) {
        ManufactOrderDetailDTO manufactOrderResponse = new ManufactOrderDetailDTO(manufactOrder);

        /* Agrega los productos usados en la manufactura */
        List<ManufactOrderProduct> ingredientResponse = manufactOrderProductService
                .findAllManufactProductsByManufactureOrder(manufactOrder);
        List<ManufactOrderProductDTO> ingredientList = new ArrayList<>();
        if (!ingredientResponse.isEmpty()) {
            for (ManufactOrderProduct ing : ingredientResponse) {
                ingredientList.add(new ManufactOrderProductDTO(ing));
            }
        }
        manufactOrderResponse.setIngredients(ingredientList);

        // /* Si necesitas las transiciones de la orden, puedes descomentar */
        // manufactOrderResponse.setTransitions(
        // manufactOrderTransitionService.findAllTransitionsByManufactOrder(manufactOrder)
        // );

        return manufactOrderResponse;
    }

    public ManufactOrderDetailWorkerDTO fillWorkerManufactOrderDetailByManufactOrder(ManufactOrder manufactOrder) {
        ManufactOrderDetailWorkerDTO manufactOrderResponse = new ManufactOrderDetailWorkerDTO(manufactOrder);

        /* Agrega los productos usados en la manufactura */
        List<ManufactOrderProduct> ingredientResponse = manufactOrderProductService
                .findAllManufactProductsByManufactureOrder(manufactOrder);
        List<ManufactOrderProductDTO> ingredientList = new ArrayList<>();
        if (!ingredientResponse.isEmpty()) {
            for (ManufactOrderProduct ing : ingredientResponse) {
                ingredientList.add(new ManufactOrderProductDTO(ing));
            }
        }
        manufactOrderResponse.setIngredients(ingredientList);

        /* Agrega las transiciones que ha tenido la orden */
        manufactOrderResponse.setTransitions(
                manufactOrderTransitionService.findTop2TransitionsByManufactOrder(manufactOrder));

        /* Verifica si la orden ya fue ejecutada y agrega los productos resultantes */
        if (manufactOrder.getManufactOrderStatus().getId() == 1) {
            manufactOrderResponse.setResultProducts(
                    transactionService.findAllTransactionsResultProductsByManufactOrder(manufactOrder));
        }

        return manufactOrderResponse;
    }

    public ManufactOrderDetailDTO findManufactProductsByManufactOrderId(Long manufactOrderId) {

        ManufactOrder manufactOrder = this.findManufactOrderById(manufactOrderId);
        ManufactOrderDetailDTO manufactOrderDetailDTO = this.fillManufactOrderDetailByManufactOrder(manufactOrder);

        /* Si la orden de manufactura se encuentra en status unfinished */
        if (manufactOrder.getManufactOrderStatus().getId() == 5) {

            manufactOrderDetailDTO = this.updateResponseManufactOrderDetail(manufactOrder, manufactOrderDetailDTO);

        } else if (manufactOrder.getManufactOrderStatus().getId() == 7
                && manufactOrder.getInventoryAffection().getId() == 2) {
            /*
             * Si la orden de manufactura se encuentra en estatus scheduled y no tiene
             * afectacion de inventario
             */

            manufactOrderDetailDTO = this.updateResponseManufactOrderDetail(manufactOrder, manufactOrderDetailDTO);

        }

        return manufactOrderDetailDTO;
    }

    public ManufactOrderDetailDTO updateResponseManufactOrderDetail(ManufactOrder manufactOrder,
            ManufactOrderDetailDTO manufactOrderDetailDTO) {

        this.checkFeasibilityOrder(manufactOrder);
        ManufactOrderDetailDTO feasibility = this.fillManufactOrderDetailByManufactOrder(manufactOrder);

        return feasibility;
    }

    @Transactional
    private void updateChangesDetailsManufactOrderProduct(Long manufactOrderProductId, boolean changeManufactFrom,
            boolean changeManufactOrderPrevious, boolean changeIngredient,
            ManufactOrderProductDTO productUpdated,
            boolean changeQuantity) {
        ManufactOrderProduct manufactOrderProduct = manufactOrderProductService
                .findManufactOrderProductById(manufactOrderProductId);
        if (changeManufactFrom) {
            manufactOrderProduct.setManufactFromChange(false);
        }
        if (changeManufactOrderPrevious) {
            manufactOrderProduct.setManufactOrderPreviousProdStatus(null);
        }
        if (changeIngredient) {
            manufactOrderProduct.setPreviousProduct(new MOProductDTO(productUpdated.getProduct()));
            manufactOrderProductService.updateManufactOrderProductDetails(manufactOrderProduct);
        }
        if (changeQuantity) {
            manufactOrderProduct.setPreviousQuantity(productUpdated.getQuantity());
            manufactOrderProduct.setQuantity(productUpdated.getQuantity());
        }

        manufactOrderProductService.updateManufactOrderProductDetails(manufactOrderProduct);
    }

    public ManufactOrder findManufactOrderById(Long manufactOrderId) {
        Optional<ManufactOrder> optional = manufactOrderRepository.findById(manufactOrderId);
        if (optional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The manufact order was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    // public ManufactOrderDetailDTO checkFeasibilityOrderById(Long manufactOrderId)
    // {
    // ManufactOrder manufactOrder = this.findManufactOrderById(manufactOrderId);
    // return this.checkFeasibilityOrder(manufactOrder);
    // }

    @Transactional
    public ManufactOrderDetailDTO processManufactOrder(Long manufactOrderId, HttpServletRequest tokenRequest) {

        ManufactOrder manufactOrder = this.findManufactOrderById(manufactOrderId);

        if (manufactOrder.getManufactOrderStatus().getId() == 7) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO10", "Request exception",
                    Collections.singletonList("The manufactureOrder is already in scheduled Status"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else {
            ManufactOrderStatus manufactOrderStatus = manufactOrderStatusService.findManufactOrderStatusById(7L);
            ManufactOrderStatus previousMOStatus = manufactOrder.getManufactOrderStatus();

            if (manufactOrder.getManufactOrderStatus().getId() == 5
                    && manufactOrder.getInventoryAffection().getId() == 1) {
                this.checkFeasibilityOrder(manufactOrder);
                List<ManufactOrderProduct> ingredientResponse = manufactOrderProductService
                        .findAllManufactProductsByManufactureOrder(manufactOrder);
                for (ManufactOrderProduct ingredient : ingredientResponse) {
                    transactionService.createOutputManufactOrderTransaction(ingredient);
                }
                manufactOrder.setManufactOrderStatus(manufactOrderStatus);
            } else if (manufactOrder.getManufactOrderStatus().getId() == 5) {
                manufactOrder.setManufactOrderStatus(manufactOrderStatus);
            } else {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO12", "Request exception",
                        Collections
                                .singletonList("The status of the manufactureOrder does not allow it to be scheduled"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            String token = tokenRequest.getHeader("Authorization").split(" ")[1];
            String email = utilService.decodeEmailJwt(token);
            manufactOrderTransitionService.generateTransition(manufactOrder, previousMOStatus, email, null);
            manufactOrderRepository.save(manufactOrder);

        }

        return this.fillManufactOrderDetailByManufactOrder(manufactOrder);
    }

    @Transactional
    public ManufactOrderDetailDTO cancelManufactOrder(ProcessMORequest processMORequest, Long manufactOrderId,
            HttpServletRequest tokenRequest) {
        ManufactOrder manufactOrder = this.findManufactOrderById(manufactOrderId);

        if (manufactOrder.getManufactOrderStatus().getId() == 4) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO09", "Request exception",
                    Collections.singletonList("The manufactureOrder is already in cancelled Status"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else {
            ManufactOrderStatus manufactOrderStatus = manufactOrderStatusService.findManufactOrderStatusById(4L);
            ManufactOrderStatus previousMOStatus = manufactOrder.getManufactOrderStatus();

            /* Si se encuentra en status scheduled y tiene afectacion de inventario */
            if (manufactOrder.getManufactOrderStatus().getId() == 7
                    && manufactOrder.getInventoryAffection().getId() == 1) {
                /*
                 * Realizar la cancelacion de la orden con afectacion de inventario agregando
                 * las entradas de los productos que se habian apartado el inventario
                 */
                transactionService.createEntryManufactOrderTransaction(manufactOrder);
                manufactOrder.setManufactOrderStatus(manufactOrderStatus);
            } else if (manufactOrder.getManufactOrderStatus().getId() == 5
                    || manufactOrder.getManufactOrderStatus().getId() == 7) {
                /*
                 * Si se encuentra en estatus unfinished o scheduled y no tiene afectacion de
                 * inventario
                 */
                manufactOrder.setManufactOrderStatus(manufactOrderStatus);
            } else {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO11", "Request exception",
                        Collections
                                .singletonList("The status of the manufactureOrder does not allow it to be cancelled"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            String token = tokenRequest.getHeader("Authorization").split(" ")[1];
            String email = utilService.decodeEmailJwt(token);
            manufactOrderTransitionService.generateTransition(manufactOrder, previousMOStatus, email, processMORequest);
            manufactOrderRepository.save(manufactOrder);
        }
        // manufactOrder.setManufactOrderStatus(manufactOrderStatusService.findManufactOrderStatusById(4L));

        return this.fillManufactOrderDetailByManufactOrder(manufactOrder);
    }

    public PageResponse findAllWorkerManufactOrder(List<Long> manufactOrderStatus,
            String createdAt, String executedAt,
            List<Long> manufactOrderType,
            String productName, Long id, String scheduledAt,
            int sz, int pg, String clm, String dir, List<Long> mOTypeValidate) {

        /*
         * Se envia para paginacion la pagina a buscar PG y el tamaño de la pagina SZ
         */
        Pageable page = PageRequest.of(pg, sz);
        if (clm != null && dir != null) {
            String columName = utilService.replaceColumnNameForManufactOrderTable(clm);
            Sort sort = utilService.replaceDirectionSort(columName, dir);
            page = PageRequest.of(pg, sz, sort);
        }

        /* Validar la busqueda por id */
        if (id == null) {
            id = 0L;
        }

        /* Aqui se separan la fecha de createdAt para obtener el rango */
        DateUtil dateCreatedUtil = new DateUtil();
        int validCreateAt = 0;
        if (createdAt != null) {
            validCreateAt = 1;
            dateCreatedUtil = utilService.getDatesFromString(createdAt);
        }

        /* Aqui se separan la fecha de executedAt para obtener el rango */
        DateUtil dateExecutedUtil = new DateUtil();
        int validExecutedAt = 0;
        if (executedAt != null) {
            validExecutedAt = 1;
            dateExecutedUtil = utilService.getDatesFromString(executedAt);
        }

        /* Aqui se separan la fecha de scheduledAt para obtener el rango */
        DateUtil dateScheduledUtil = new DateUtil();
        int validScheduledAt = 0;
        if (executedAt != null) {
            validScheduledAt = 1;
            dateScheduledUtil = utilService.getDatesFromString(executedAt);
        }

        /*
         * Se validan los campos para los filtros
         */
        int manufactOrderStatusSize = (manufactOrderStatus == null ? 0 : manufactOrderStatus.size());
        int manufactOrderTypeSize = (manufactOrderType == null ? 0 : manufactOrderType.size());

        Page<ManufactOrder> manufactOrders = manufactOrderRepository.findAllWorkersManufactOrderWithPaginationFilters(
                manufactOrderStatusSize,
                manufactOrderStatus,
                validCreateAt, dateCreatedUtil.getInitDate(), dateCreatedUtil.getEndDate(),
                validExecutedAt, dateExecutedUtil.getInitDate(), dateExecutedUtil.getEndDate(),
                manufactOrderTypeSize, manufactOrderType,
                productName, id,
                validScheduledAt, dateScheduledUtil.getInitDate(), dateScheduledUtil.getEndDate(),
                mOTypeValidate,
                page);

        List<ManufactOrderDetailWorkerDTO> manufactOrderResponses = new ArrayList<>();
        if (!manufactOrders.isEmpty()) {
            for (ManufactOrder order : manufactOrders) {
                manufactOrderResponses.add(this.fillWorkerManufactOrderDetailByManufactOrder(order));
            }
        }
        return this.fillPageManufactOrderResponse(manufactOrders, manufactOrderResponses);

    }

    public void findWorkerManufactOrderDetailById(Worker worker) {
        if (worker.getManufactOrder().getManufactOrderStatus().getId() == 7
                && worker.getManufactOrder().getInventoryAffection().getId() == 2) {
            this.checkFeasibilityOrder(worker.getManufactOrder());
        }
    }

    public ManufactOrder findWorkerManufactOrderById(Long manufactOrderId, List<Long> mOTypeValidate) {
        Optional<ManufactOrder> optionalWorker = manufactOrderRepository
                .findByIdAndManufactOrderStatus_IdIsNot(manufactOrderId, 5L);

        if (optionalWorker.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The manufact order was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalWorker.get();
    }

    public List<ManufactOrderStatus> findAllManufactOrderStatus() {
        return manufactOrderStatusService.findAllManufactOrderStatus();
    }

    @Transactional
    public void startWorkerManufactOrder(ManufactOrder manufactOrder, Users user) {

        // Validación: cancelada
        if (manufactOrder.getManufactOrderStatus().getId() == 4) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK01", "Request exception",
                            Collections.singletonList(
                                    "The manufactureOrder cannot be executed because it is in cancelled status"))));
        }
        // Validación: pausada → reanudar
        else if (manufactOrder.getManufactOrderStatus().getId() == 2) {
            ManufactOrderStatus inProgressStatus = manufactOrderStatusService.findManufactOrderStatusById(3L);

            manufactOrder.setManufactOrderStatus(inProgressStatus);
            manufactOrderRepository.save(manufactOrder);

        }
        // Validación: ya en progreso
        else if (manufactOrder.getManufactOrderStatus().getId() == 3) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK04", "Request exception",
                            Collections.singletonList("The manufactureOrder is already in this status"))));
        }
        // Validación: agendada → iniciar ejecución
        else if (manufactOrder.getManufactOrderStatus().getId() == 7) {
            ManufactOrderStatus inProgressStatus = manufactOrderStatusService.findManufactOrderStatusById(3L);

            if (manufactOrder.getInventoryAffection().getId() == 1) {
                // Con reserva de inventario
                transactionService.updateOutputWorkerManufactOrderTransaction(manufactOrder);
                List<ManufactOrderProduct> ingredientResponse = manufactOrderProductService
                        .findAllManufactProductsByManufactureOrder(manufactOrder);

                for (ManufactOrderProduct ingredient : ingredientResponse) {
                    if (ingredient.getManufactOrderProdStatus().getId() == 7) {
                        transactionService.createOutputWorkerManufactOrderTransaction(manufactOrder, ingredient);
                    }
                }
                manufactOrder.setManufactOrderStatus(inProgressStatus);
            } else {
                // Sin reserva de inventario
                this.checkFeasibilityOrder(manufactOrder);
                List<ManufactOrderProduct> ingredientResponse = manufactOrderProductService
                        .findAllManufactProductsByManufactureOrder(manufactOrder);

                for (ManufactOrderProduct ingredient : ingredientResponse) {
                    transactionService.createOutputWorkerManufactOrderTransaction(manufactOrder, ingredient);
                }
                manufactOrder.setManufactOrderStatus(inProgressStatus);
            }

            manufactOrderRepository.save(manufactOrder);
        }
        // En cualquier otro estado no se puede ejecutar
        else {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK03", "Request exception",
                            Collections.singletonList(
                                    "The status of the manufactureOrder does not allow it to be executed"))));
        }
    }

    @Transactional
    public void pauseWorkerManufactOrder(Worker worker, ProcessMORequest processMORequest) {

        /* Si se encuentra cancelado */
        if (worker.getManufactOrder().getManufactOrderStatus().getId() == 4) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01WRK01", "Request exception",
                    Collections.singletonList(
                            "The manufactureOrder cannot be executed because it is in cancelled status"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else if (worker.getManufactOrder().getManufactOrderStatus().getId() == 1) {
            /* Si ya se encuentra ejecutado */
            ErrorDetailResponse errors = new ErrorDetailResponse("C01WRK09", "Request exception",
                    Collections
                            .singletonList("The manufactureOrder cannot be paused because it is in Executed status"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else if (worker.getManufactOrder().getManufactOrderStatus().getId() == 8) {
            /* Si la orden se encuentra en estado de crear transacciones */
            ErrorDetailResponse errors = new ErrorDetailResponse("C01WRK10", "Request exception",
                    Collections.singletonList("The status of the manufactureOrder does not allow it to be paused"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else if (worker.getManufactOrder().getManufactOrderStatus().getId() == 2) {
            /* si ya se encuentra en paused */
            ErrorDetailResponse errors = new ErrorDetailResponse("C01WRK04", "Request exception",
                    Collections.singletonList("The manufactureOrder is already in this status"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else if (worker.getManufactOrder().getManufactOrderStatus().getId() == 3) {
            /* Si se encuentra en inProcess */
            ManufactOrderStatus manufactOrderStatus = manufactOrderStatusService.findManufactOrderStatusById(2L);
            worker.getManufactOrder().setManufactOrderStatus(manufactOrderStatus);
            manufactOrderRepository.save(worker.getManufactOrder());

        } else {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01WRK03", "Request exception",
                    Collections.singletonList("The status of the manufactureOrder does not allow it to be executed"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

    }

    @Transactional
    public void finishProgressManufactOrder(Worker worker, FinishMORequest finishMORequest) {

        // Validación: ya ejecutada
        if (worker.getManufactOrder().getManufactOrderStatus().getId() == 1) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK04", "Request exception",
                            Collections.singletonList("The manufactureOrder is already in this status"))));
        }

        // Validación: debe estar en creación de transacciones
        if (worker.getManufactOrder().getManufactOrderStatus().getId() != 8) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK08", "Request exception",
                            Collections.singletonList(
                                    "The status of the manufactureOrder does not allow it to be finished"))));
        }

        // Validación: debe tener al menos un producto generado
        if (finishMORequest.getResultProducts() != null && !finishMORequest.getResultProducts().isEmpty()) {
            for (ResultProductRequest resProd : finishMORequest.getResultProducts()) {
                transactionService.createEntryManufacturedProducts(worker.getManufactOrder(), resProd);
            }
        } else {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK06", "Request exception",
                            Collections.singletonList(
                                    "To finalize the manufacturing order, you must have at least one product generated"))));
        }

        // Actualizar estado a ejecutada
        ManufactOrderStatus executedStatus = manufactOrderStatusService.findManufactOrderStatusById(1L);
        worker.getManufactOrder().setManufactOrderStatus(executedStatus);
        worker.getManufactOrder().setExecutedAt(LocalDateTime.now());
        manufactOrderRepository.save(worker.getManufactOrder());

    }

    @Transactional
    public void cancelWorkerManufactOrder(Worker worker, ProcessMORequest processMORequest) {

        Long statusId = worker.getManufactOrder().getManufactOrderStatus().getId();

        // Si la orden ya está cancelada
        if (statusId == 4) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK04", "Request exception",
                            Collections.singletonList("The manufactureOrder is already in this status"))));
        }

        // Si la orden ya está ejecutada
        if (statusId == 1) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK07", "Request exception",
                            Collections.singletonList(
                                    "The manufactureOrder cannot be cancelled because it is in Executed status"))));
        }

        // Si la orden está en creación de transacciones
        if (statusId == 8) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK11", "Request exception",
                            Collections.singletonList(
                                    "The status of the manufactureOrder does not allow it to be cancelled"))));
        }

        ManufactOrderStatus cancelledStatus = manufactOrderStatusService.findManufactOrderStatusById(4L);

        // Si está programada y con afectación de inventario → revertir inventario
        if (statusId == 7 && worker.getManufactOrder().getInventoryAffection().getId() == 1) {
            transactionService.createEntryManufactOrderTransaction(worker.getManufactOrder());
        }

        // Si está en progreso o pausada, antes se revisaban pasos → ahora no se hace
        // nada adicional
        // else if (statusId == 3 || statusId == 2) { }

        // Cambiar estado a cancelado
        worker.getManufactOrder().setManufactOrderStatus(cancelledStatus);
        manufactOrderRepository.save(worker.getManufactOrder());

    }

    @Transactional
    /**
     * Crea una transición para cancelar una orden de manufactura desde el lado del
     * trabajador.
     *
     * @param worker trabajador que ejecuta la acción
     * @throws BadRequestException si la orden ya está cancelada o no está en
     *                             producción.
     */
    public void createTransactionManufactOrder(Worker worker) {
        ManufactOrder order = worker.getManufactOrder();
        Long statusId = order.getManufactOrderStatus().getId();

        // Validar si la orden ya está cancelada
        if (statusId == 8) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK04", "Request exception",
                            Collections.singletonList("The manufactureOrder is already in this status"))));
        }

        // Validar si la orden está en estado de producción
        if (statusId != 3) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01WRK12", "Request exception",
                            Collections.singletonList(
                                    "The status of the manufactureOrder does not allow generate transactions"))));
        }

        // Guardar estado anterior y cambiar a "cancelado"
        ManufactOrderStatus cancelledStatus = manufactOrderStatusService.findManufactOrderStatusById(8L);
        order.setManufactOrderStatus(cancelledStatus);
        manufactOrderRepository.save(order);
    }

}
