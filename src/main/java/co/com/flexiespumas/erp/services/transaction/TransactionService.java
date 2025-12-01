package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProduct;
import co.com.flexiespumas.erp.entities.product.Batche;
import co.com.flexiespumas.erp.entities.transaction.Transaction;
import co.com.flexiespumas.erp.entities.transaction.TransactionStatus;
import co.com.flexiespumas.erp.entities.transaction.TransactionType;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.objects.DateUtil;
import co.com.flexiespumas.erp.objects.worker.ResultProductDTO;
import co.com.flexiespumas.erp.repositories.transaction.ClientRepository;
import co.com.flexiespumas.erp.repositories.transaction.TransactionRepository;
import co.com.flexiespumas.erp.request.transaction.BatcheRequest;
import co.com.flexiespumas.erp.request.transaction.BillRequest;
import co.com.flexiespumas.erp.request.transaction.TransactionRequest;
import co.com.flexiespumas.erp.request.worker.ResultProductRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.UtilService;
import co.com.flexiespumas.erp.services.manufactorder.ManufactOrderProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final ClientRepository clientRepository;

    @Autowired
    TransactionRepository transactionRepository;

    @Autowired
    ProviderService providerService;

    @Autowired
    BatcheService batcheService;

    @Autowired
    ClientService clientService;

    @Autowired
    TransactionTypeService transactionTypeService;

    @Autowired
    TransactionStatusService transactionStatusService;

    @Autowired
    ManufactOrderProductService manufactOrderProductService;

    @Autowired
    UtilService utilService;

    @Autowired
    BillService billService;

    TransactionService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional

    public List<Transaction> findAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction createTransaction(TransactionRequest transactionRequest, Long productId) {

        Transaction transaction = new Transaction();
        // Entry
        if (transactionRequest.getTransactionTypeId() == 1) {
            if (transactionRequest.getProviderId() == null ||
                    transactionRequest.getExpirationBatcheDate() == null) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA01", "Request exception",
                        Collections.singletonList("The purchase transaction need a providerId and expirationDate"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            transaction.setProvider(providerService.findProviderById(transactionRequest.getProviderId()));
            if (LocalDateTime.now().isAfter(transactionRequest.getExpirationBatcheDate().atStartOfDay().plusDays(1))) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA02", "Request exception",
                        Collections.singletonList("The expirationDate " + transactionRequest.getExpirationBatcheDate()
                                + " is not valid date, please verify"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            BatcheRequest batcheRequest = new BatcheRequest();
            batcheRequest.setCode(transactionRequest.getBatcheCode());
            batcheRequest.setExpirationDate(transactionRequest.getExpirationBatcheDate());
            batcheRequest.setQuantity(transactionRequest.getQuantity());
            transaction.setBatche(batcheService.createBatcheProduct(batcheRequest, productId));

        }
        // Output
        else if (transactionRequest.getTransactionTypeId() == 2) {
            if (transactionRequest.getClientId() == null) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA03", "Request exception",
                        Collections.singletonList("The purchase transaction need a clientId"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            transaction.setClient(clientService.findClientById(transactionRequest.getClientId()));
            Batche batche = batcheService.findBatcheByCodeAndProduct(transactionRequest.getBatcheCode(), productId);
            if ((batche.getQuantity() - transactionRequest.getQuantity()) < 0) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA04", "Request exception",
                        Collections.singletonList(
                                "Invalid transaction, the quantity requested is less than the quantity of the batche"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            batche.setQuantity(batche.getQuantity() - transactionRequest.getQuantity());
            transaction.setBatche(batche);
            batcheService.updateInfoBatche(batche);
        }

        TransactionType transactionType = transactionTypeService
                .findTransactionTypeById(transactionRequest.getTransactionTypeId());
        TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(1L);

        transaction.setTransactionType(transactionType);
        transaction.setTransactionStatus(transactionStatus);
        transaction.setAmount(transactionRequest.getUnitAmount());
        transaction.setQuantity(transactionRequest.getQuantity());
        transaction.setCreateAt(LocalDateTime.now());
        if (transactionRequest.getEvidenceUrl() != null) {
            transaction.setEvidenceKey(utilService.saveFileS3(transactionRequest.getEvidenceUrl()));
            transaction.setEvidenceUrl(utilService.getUrlFileS3(transaction.getEvidenceKey()));
        }
        if (transactionRequest.getDescription() != null) {
            transaction.setDescription(transactionRequest.getDescription());
        }

        transactionRepository.save(transaction);
        this.updateQuantityProductByTransaction(transaction, productId);

        if (transactionRequest.getTransactionTypeId() == 1) {
            BillRequest billRequest = new BillRequest();
            billRequest.setCode(transactionRequest.getCode());
            billRequest.setDescription(transactionRequest.getDescription());
            billRequest.setIva(transactionRequest.getIva());
            billRequest.setDiscount(transactionRequest.getDiscount());
            billRequest.setClientId(1L);
            billRequest.setBillTypeId(transactionRequest.getTransactionTypeId());
            billRequest.setTransactionId(transaction.getId());
            billRequest.setSubtotal(transaction.getAmount());
            billService.createBill(billRequest);
        }
        if (transactionRequest.getTransactionTypeId() == 2) {
            BillRequest billRequest = new BillRequest();
            billRequest.setCode(transactionRequest.getCode());
            billRequest.setDescription(transactionRequest.getDescription());
            billRequest.setIva(transactionRequest.getIva());
            billRequest.setDiscount(transactionRequest.getDiscount());
            billRequest.setClientId(transactionRequest.getClientId());
            billRequest.setBillTypeId(transactionRequest.getTransactionTypeId());
            billRequest.setTransactionId(transaction.getId());
            billRequest.setSubtotal(transaction.getAmount());
            billService.createBill(billRequest);
        }


        return transaction;
    }

    @Transactional
    private void updateQuantityProductByTransaction(Transaction transaction, Long productId) {
        boolean restock = false;
        boolean active = false;

        Long calculateEntry = transactionRepository.calculateEntryProductInTransaction(productId);
        Long calculateOutput = transactionRepository.calculateOutputProductInTransaction(productId);
        Long quantityProduct = calculateEntry - calculateOutput;

        /* Transaction type de salida */
        if (transaction.getTransactionType().getId() == 2) {
            if (calculateEntry > 0) {
                if (transaction.getBatche().getProduct().getProductStatus().getId() == 2) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA05", "Request exception",
                            Collections.singletonList("Invalid transaction, the product is inactive"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                if (transaction.getBatche().getProduct().getProductStatus().getId() == 3) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA06", "Request exception",
                            Collections.singletonList("Invalid transaction, the product is in restock"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                if (quantityProduct < 0) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA07", "Request exception",
                            Collections.singletonList("Insufficient quantity of product"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                if (quantityProduct <= transaction.getBatche().getProduct().getMinStock()) {
                    restock = true;
                }
                transactionRepository.updateQuantityProductByTransaction(productId);
            } else {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA08", "Request exception",
                        Collections.singletonList("Invalid transaction, the product is out of stock"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
        } else {
            /* Transaction type de entrada */

            if (transaction.getBatche().getProduct().getProductStatus().getId() == 3) {
                if (quantityProduct > transaction.getBatche().getProduct().getMinStock()) {
                    active = true;
                }
            }
            transactionRepository.updateQuantityProductByTransaction(productId);
        }

        if (restock) {
            transactionRepository.updateProductStatusRestock(productId, 3L);
        } else if (active) {
            transactionRepository.updateProductStatusRestock(productId, 1L);
        }
    }

    /*
     * Busqueda de transacciones con paginacion
     */
    public Page<Transaction> findAllTransactionsByProductIdWithPagination(Long productId, List<Long> transactionTypes,
            List<Long> batches,
            String providerOrClient, String transactionDate, List<Long> transactionStatus,
            int sz, int pg, String clm, String dir) {
        /*
         * Se envia para paginacion la pagina a buscar PG y el tamaño de la pagina SZ
         */
        Pageable page = PageRequest.of(pg, sz);
        if (clm != null && dir != null) {
            String columName = utilService.replaceColumNameForTransactionTable(clm);
            Sort sort = utilService.replaceDirectionSort(columName, dir);
            page = PageRequest.of(pg, sz, sort);
        }

        /*
         * Se validan los campos para los filtros
         */
        int transTypeSize = (transactionTypes == null ? 0 : transactionTypes.size());
        int batcheSize = (batches == null ? 0 : batches.size());
        int transStatusSize = (transactionStatus == null ? 0 : transactionStatus.size());

        DateUtil dateUtil = new DateUtil();
        int validateDate = 0;
        if (transactionDate != null) {
            validateDate = 1;
            dateUtil = utilService.getDatesFromString(transactionDate);
        }

        Page<Transaction> transactions = transactionRepository.findAllTransactionsByProductIdWithPaginationFilters(
                productId,
                transTypeSize, transactionTypes, batcheSize, batches, providerOrClient, validateDate,
                dateUtil.getInitDate(),
                dateUtil.getEndDate(), transStatusSize, transactionStatus, page);

        return transactions;
    }

    public List<Transaction> findAllTransactionsByProductId(Long productId) {
        return transactionRepository.findAllTransactionsByProductId(productId);
    }

    public Transaction findTransactionById(Long transactionId) {
        Optional<Transaction> transactionOptional = transactionRepository.findById(transactionId);
        if (transactionOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The transaction was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return transactionOptional.get();
    }

    @Transactional
    public Transaction updateTransaction(TransactionRequest updateTransactionRequest, Long transactionId) {
        // Buscar la transacción existente
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new BadRequestException(
                        new ErrorResponse(new ErrorDetailResponse("C01TRA05", "Request exception",
                                Collections.singletonList("Transaction with id " + transactionId + " not found")))));

        // Actualizar campos
        if (updateTransactionRequest.getProviderId() != null) {
            transaction.setProvider(providerService.findProviderById(updateTransactionRequest.getProviderId()));
        }

        if (updateTransactionRequest.getClientId() != null) {
            transaction.setClient(clientService.findClientById(updateTransactionRequest.getClientId()));
        }

        if (updateTransactionRequest.getBatcheCode() != null) {
            Batche batche = batcheService.findBatcheByCodeAndProduct(
                    updateTransactionRequest.getBatcheCode(),
                    transaction.getBatche().getProduct().getId());
            transaction.setBatche(batche);
        }

        if (updateTransactionRequest.getUnitAmount() != null) {
            transaction.setAmount(updateTransactionRequest.getUnitAmount());
        }

        if (updateTransactionRequest.getQuantity() != null) {
            transaction.setQuantity(updateTransactionRequest.getQuantity());
        }

        if (updateTransactionRequest.getDescription() != null) {
            transaction.setDescription(updateTransactionRequest.getDescription());
        }

        // Si envían nueva evidencia, reemplazar
        if (updateTransactionRequest.getEvidenceUrl() != null) {
            transaction.setEvidenceKey(utilService.saveFileS3(updateTransactionRequest.getEvidenceUrl()));
            transaction.setEvidenceUrl(utilService.getUrlFileS3(transaction.getEvidenceKey()));
        }

        transaction.setUpdateAt(LocalDateTime.now());

        // Guardar
        return transactionRepository.save(transaction);
    }

    public Transaction deleteTransactionById(Long transactionId) {

        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new BadRequestException(
                        new ErrorResponse(new ErrorDetailResponse("C01TRA05", "Request exception",
                                Collections.singletonList("Transaction with id " + transactionId + " not found")))));

        transaction.setTransactionStatus(transactionStatusService.findTransactionStatusById(2L));
        transactionRepository.save(transaction);

        return transaction;
    }

    public Transaction findTransactionsByIdAndProductId(Long productId, Long transactionId) {
        Optional<Transaction> transactionOptional = transactionRepository.findTransactionsByIdAndProductId(productId,
                transactionId);
        if (transactionOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA09", "Request exception",
                    Collections.singletonList(
                            "The transaction was not found verify the transactionId exist or the product is associated with the id"));
            throw new NotFoundException(new ErrorResponse(errors));
        }

        return transactionOptional.get();
    }

    @Transactional
    public Transaction uploadEvidenceUrlProductTransaction(Long productId, Long transactionId, MultipartFile file) {
        Transaction transaction = this.findTransactionsByIdAndProductId(productId, transactionId);
        transaction.setEvidenceKey(utilService.saveFileS3(file));
        transaction.setEvidenceUrl(utilService.getUrlFileS3(transaction.getEvidenceKey()));
        return transaction;
    }

    @Transactional
    public void createOutputManufactOrderTransaction(ManufactOrderProduct ingredient) {

        List<Batche> batcheList = batcheService.findAllBatcheProductsWithInventory(ingredient.getProduct());
        Long validateQuantity = ingredient.getQuantity().longValue();
        boolean completed = false;
        if (!batcheList.isEmpty()) {
            if (ingredient.getManufactOrderProdStatus().getId() == 6L) {
                for (Batche batche : batcheList) {
                    this.createTransactionManufactOrder(batche, 0L, batche.getQuantity(), ingredient.getManufactOrder(),
                            ingredient.getProduct().getId(), true);
                }
            } else if (ingredient.getManufactOrderProdStatus().getId() != 7L) {
                for (Batche batche : batcheList) {
                    if ((batche.getQuantity() - validateQuantity) >= 0) {
                        // batche.setQuantity((long) (batche.getQuantity() - validateQuantity));
                        Long remain = batche.getQuantity() - validateQuantity;
                        this.createTransactionManufactOrder(batche, remain, validateQuantity,
                                ingredient.getManufactOrder(), ingredient.getProduct().getId(), false);
                        completed = true;
                        break;
                    } else {
                        validateQuantity = validateQuantity - batche.getQuantity();
                        this.createTransactionManufactOrder(batche, 0L, batche.getQuantity(),
                                ingredient.getManufactOrder(), ingredient.getProduct().getId(), false);
                        // batche.setQuantity(0L);
                    }
                }
                if (!completed) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA10", "Request exception",
                            Collections.singletonList("Batches do not contain enough inventory to satisfy the order"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
            }

            // batcheService.updateInfoBatches(batcheList);
        } else if (batcheList.isEmpty() && (ingredient.getManufactOrderProdStatus().getId() != 6L
                && ingredient.getManufactOrderProdStatus().getId() != 7L)) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MFTO13", "Request exception",
                    Collections.singletonList("The manufacture order cannot be scheduled, insufficient inventory"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
    }

    @Transactional
    public void updateOutputWorkerManufactOrderTransaction(ManufactOrder manufactOrder) {

        List<Transaction> transactions = transactionRepository
                .findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_Id(manufactOrder, 2L, 2L);
        TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(3L);
        List<Transaction> transactionsUpdated = new ArrayList<>();
        for (Transaction transaction : transactions) {
            transaction.setTransactionStatus(transactionStatus);
            transactionsUpdated.add(transaction);
        }
        transactionRepository.saveAll(transactionsUpdated);
    }

    @Transactional
    public void createOutputWorkerManufactOrderTransaction(ManufactOrder manufactOrder,
            ManufactOrderProduct ingredient) {

        List<Batche> batcheList = batcheService.findAllBatcheProductsWithInventory(ingredient.getProduct());
        Long validateQuantity = ingredient.getQuantity().longValue();
        boolean completed = false;
        if (!batcheList.isEmpty()) {
            /* Disponible atraves de alternativos */
            if (ingredient.getManufactOrderProdStatus().getId() == 6L) {
                for (Batche batche : batcheList) {
                    this.createWorkerTransactionManufactOrder(batche, 0L, batche.getQuantity(),
                            ingredient.getManufactOrder(), ingredient.getProduct().getId(), true);
                }
            } else {
                for (Batche batche : batcheList) {
                    if ((batche.getQuantity() - validateQuantity) >= 0) {
                        Long remain = batche.getQuantity() - validateQuantity;
                        this.createWorkerTransactionManufactOrder(batche, remain, validateQuantity,
                                ingredient.getManufactOrder(), ingredient.getProduct().getId(), false);
                        completed = true;
                        break;
                    } else {
                        validateQuantity = validateQuantity - batche.getQuantity();
                        this.createWorkerTransactionManufactOrder(batche, 0L, batche.getQuantity(),
                                ingredient.getManufactOrder(), ingredient.getProduct().getId(), false);
                    }
                }
                if (!completed) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01TRA10", "Request exception",
                            Collections.singletonList("Batches do not contain enough inventory to satisfy the order"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
            }
        }

        if (batcheList.isEmpty() && (ingredient.getManufactOrderProdStatus().getId() != 6L)) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01WRK02", "Request exception",
                    Collections.singletonList("The manufactureOrder cannot be executed, insufficient inventory"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
    }

    @Transactional
    public void createTransactionManufactOrder(Batche batche, Long remain, Long out, ManufactOrder manufactOrder,
            Long productId, boolean alternative) {
        Transaction transaction = new Transaction();
        // Output
        batche.setQuantity(remain);
        transaction.setBatche(batche);
        batcheService.updateInfoBatche(batche);

        TransactionType transactionType = transactionTypeService.findTransactionTypeById(2L);
        TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(2L);

        transaction.setTransactionType(transactionType);
        transaction.setTransactionStatus(transactionStatus);
        // transaction.setAmount(0D);
        transaction.setQuantity(out);
        transaction.setCreateAt(LocalDateTime.now());
        transaction.setDescription("Outbound transaction generated by manufacturing order " + manufactOrder.getId());
        transaction.setManufactOrder(manufactOrder);

        transactionRepository.save(transaction);
        if (alternative) {
            Long calculateEntry = transactionRepository.calculateEntryProductInTransaction(productId);
            Long calculateOutput = transactionRepository.calculateOutputProductInTransaction(productId);
            Long quantityProduct = calculateEntry - calculateOutput;
            transactionRepository.updateQuantityProductByTransaction(productId);

            if (quantityProduct <= transaction.getBatche().getProduct().getMinStock()
                    && transaction.getBatche().getProduct().getProductStatus().getId() == 1) {
                transactionRepository.updateProductStatusRestock(productId, 3L);
            }
        } else {
            this.updateQuantityProductByTransaction(transaction, productId);
        }
    }

    @Transactional
    public void createWorkerTransactionManufactOrder(Batche batche, Long remain, Long out, ManufactOrder manufactOrder,
            Long productId, boolean alternative) {
        Transaction transaction = new Transaction();
        // Output
        batche.setQuantity(remain);
        transaction.setBatche(batche);
        batcheService.updateInfoBatche(batche);

        TransactionType transactionType = transactionTypeService.findTransactionTypeById(2L);
        TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(3L);

        transaction.setTransactionType(transactionType);
        transaction.setTransactionStatus(transactionStatus);
        transaction.setQuantity(out);
        transaction.setCreateAt(LocalDateTime.now());
        transaction.setDescription("Manufacture order #" + manufactOrder.getId()
                + " cancelled, reserved inventory is reinstated in transaction #" + transaction.getId());
        transaction.setManufactOrder(manufactOrder);

        transactionRepository.save(transaction);
        if (alternative) {
            Long calculateEntry = transactionRepository.calculateEntryProductInTransaction(productId);
            Long calculateOutput = transactionRepository.calculateOutputProductInTransaction(productId);
            Long quantityProduct = calculateEntry - calculateOutput;
            transactionRepository.updateQuantityProductByTransaction(productId);

            if (quantityProduct <= transaction.getBatche().getProduct().getMinStock()
                    && transaction.getBatche().getProduct().getProductStatus().getId() == 1) {
                transactionRepository.updateProductStatusRestock(productId, 3L);
            }
        } else {
            this.updateQuantityProductByTransaction(transaction, productId);
        }
    }

    @Transactional
    public void createEntryManufactOrderTransaction(ManufactOrder manufactOrder) {
        List<Transaction> transactions = new ArrayList<>();
        if (manufactOrder.getManufactOrderStatus().getId() == 7) {
            transactions = transactionRepository
                    .findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_Id(manufactOrder, 2L, 2L);
        } else {
            transactions = transactionRepository
                    .findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_Id(manufactOrder, 3L, 2L);
        }

        for (Transaction transaction : transactions) {

            TransactionType transactionType = transactionTypeService.findTransactionTypeById(1L);
            TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(3L);

            transaction.getBatche().setQuantity(transaction.getBatche().getQuantity() + transaction.getQuantity());
            // transaction.setBatche(batche);
            batcheService.updateInfoBatche(transaction.getBatche());

            Transaction entry = new Transaction();
            entry.setTransactionType(transactionType);
            entry.setTransactionStatus(transactionStatus);
            entry.setQuantity(transaction.getQuantity());
            entry.setCreateAt(LocalDateTime.now());
            entry.setBatche(transaction.getBatche());
            // entry.setDescription("Inbound transaction generated by manufacturing order
            // "+manufactOrder.getId());
            entry.setDescription("Manufacture order #" + manufactOrder.getId()
                    + " cancelled, reserved inventory is reinstated in transaction #" + transaction.getId());
            entry.setManufactOrder(manufactOrder);

            transactionRepository.save(entry);

            this.updateQuantityProductByTransaction(transaction, transaction.getBatche().getProduct().getId());
        }
    }

    @Transactional
    public void createEntryManufacturedProducts(ManufactOrder manufactOrder, ResultProductRequest resProd) {
        Transaction transaction = new Transaction();
        Batche batche = batcheService.createManufacturedProductBatche(resProd);
        transaction.setBatche(batche);

        TransactionType transactionType = transactionTypeService.findTransactionTypeById(1L);
        TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(1L);

        transaction.setTransactionType(transactionType);
        transaction.setTransactionStatus(transactionStatus);
        // transaction.setAmount(0D);
        transaction.setQuantity(resProd.getQuantity());
        transaction.setCreateAt(LocalDateTime.now());
        transaction.setDescription("Transaction generated for the manufacture order " + manufactOrder.getId());
        transaction.setManufactOrder(manufactOrder);

        transactionRepository.save(transaction);

        this.updateQuantityProductByTransaction(transaction, resProd.getProductId());
    }

    @Transactional
    public void createEntryStepCancellation(ManufactOrder manufactOrder) {
        // Buscar todos los productos asociados a la orden de manufactura
        List<ManufactOrderProduct> ingredients = manufactOrderProductService
                .findAllManufactProductsByManufactureOrder(manufactOrder);

        if (!ingredients.isEmpty()) {
            for (ManufactOrderProduct prod : ingredients) {
                // Buscar las transacciones relacionadas a este producto
                List<Transaction> transactions = transactionRepository
                        .findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_IdAndBatche_Product(
                                manufactOrder, 3L, 2L, prod.getProduct());

                for (Transaction transaction : transactions) {
                    TransactionType transactionType = transactionTypeService.findTransactionTypeById(1L); // entrada
                    TransactionStatus transactionStatus = transactionStatusService.findTransactionStatusById(3L); // completada

                    // Devolver al batch la cantidad reservada
                    transaction.getBatche().setQuantity(
                            transaction.getBatche().getQuantity() + transaction.getQuantity());
                    batcheService.updateInfoBatche(transaction.getBatche());

                    // Crear nueva transacción de entrada para dejar rastro
                    Transaction entry = new Transaction();
                    entry.setTransactionType(transactionType);
                    entry.setTransactionStatus(transactionStatus);
                    entry.setQuantity(transaction.getQuantity());
                    entry.setCreateAt(LocalDateTime.now());
                    entry.setBatche(transaction.getBatche());
                    entry.setDescription("Manufacture order #" + manufactOrder.getId()
                            + " cancelled, reserved inventory is reinstated in transaction #" + transaction.getId());
                    entry.setManufactOrder(manufactOrder);

                    transactionRepository.save(entry);

                    // Actualizar stock del producto
                    this.updateQuantityProductByTransaction(
                            transaction,
                            transaction.getBatche().getProduct().getId());
                }
            }
        }
    }

    public List<ResultProductDTO> findAllTransactionsResultProductsByManufactOrder(ManufactOrder manufactOrder) {
        List<ResultProductDTO> resultProducts = new ArrayList<>();
        List<Transaction> transactions = transactionRepository
                .findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_Id(manufactOrder, 1L, 1L);
        if (!transactions.isEmpty()) {
            for (Transaction transact : transactions) {
                resultProducts.add(new ResultProductDTO(transact));
            }
        }
        return resultProducts;
    }

    // public PageResponse fillPageTransactionResponse(Page<Transaction>
    // pageRequest, Object contentRequest) {
    //
    // PageResponse pageResponse = new PageResponse();
    // pageResponse.setContent(contentRequest);
    // pageResponse.setPageable(pageRequest.getPageable());
    // pageResponse.setLast(pageRequest.isLast());
    // pageResponse.setTotalPages(pageRequest.getTotalPages());
    // pageResponse.setTotalElements(pageRequest.getTotalElements());
    // pageResponse.setSize(pageRequest.getSize());
    // pageResponse.setNumber(pageRequest.getNumber());
    // pageResponse.setSort(pageRequest.getSort());
    // pageResponse.setFirst(pageRequest.isFirst());
    // pageResponse.setNumberOfElements(pageRequest.getNumberOfElements());
    // pageResponse.setEmpty(pageRequest.isEmpty());
    //
    // return pageResponse;
    // }

}
