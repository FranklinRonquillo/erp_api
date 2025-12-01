package co.com.flexiespumas.erp.controllers.product;

import co.com.flexiespumas.erp.entities.product.Batche;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.transaction.Transaction;
import co.com.flexiespumas.erp.objects.Meta;
import co.com.flexiespumas.erp.request.inventory.ProductRequest;
import co.com.flexiespumas.erp.request.transaction.BatcheRequest;
import co.com.flexiespumas.erp.request.transaction.TransactionRequest;
import co.com.flexiespumas.erp.responses.product.ProductResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.inventory.ProductService;
import co.com.flexiespumas.erp.services.transaction.BatcheService;
import co.com.flexiespumas.erp.services.transaction.TransactionService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    TransactionService transactionService;

    @Autowired
    BatcheService batcheService;

    // Metodos GET

    /**
     * Find all products and relations with pagination default response.
     *
     * @param pst
     * @param sk
     * @param ctg
     * @param tg
     * @param brd
     * @param pty
     * @param prn
     * @param sz
     * @param pg
     * @param clm
     * @param dir
     * @return the products and relations
     */
    /*
     * Metodo utilizado para listar todos los productos y sus relaciones con
     * paginacion
     */
    // @GetMapping(path = "", produces = {MediaType.APPLICATION_JSON_VALUE})
    // public DefaultResponse findAllProductsAndRelations(@RequestParam(required =
    // false) List<Long> pst,
    // @RequestParam(required = false) String sk,
    // @RequestParam(required = false) List<Long> ctg,
    // @RequestParam(required = false) List<Long> tg,
    // @RequestParam(required = false) List<Long> brd,
    // @RequestParam(required = false) List<Long> pty,
    // @RequestParam(required = false) String prn,
    // @RequestParam(required = false) String ltodr,
    // @RequestParam(required = false) String ltsl,
    // @RequestParam int sz,
    // @RequestParam int pg,
    // @RequestParam(required = false) String clm,
    // @RequestParam(required = false) String dir) {
    // return new
    // DefaultResponse(productService.findAllProductsAndRelationsWithPagination(pst,
    // sk, ctg, tg, brd, pty, prn, sz, pg, clm, dir));
    // }

    /**
     * Find all products and relations default response.
     *
     * @return
     */
    /* Metodo utilizado para listar todos los productos y sus relaciones */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ProductResponse>> findAllProductsAndRelations() {
        return new DefaultResponse<>(productService.findAllProductsAndRelations());
    }

    /**
     * Find all products actives and relations default response.
     *
     * @return
     */
    /* Metodo utilizado para listar todos los productos activos y sus relaciones */
    @GetMapping(path = "/actives", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ProductResponse>> findAllProductsActivesAndRelations() {
        return new DefaultResponse<>(productService.findAllProductsActivesAndRelations());
    }

    /**
     * Find product by id and relations default response.
     *
     * @param productId the product id
     * @return
     */
    /*
     * Metodo utilizado para obtener el detalle de un producto por medio de su Id y
     * sus relaciones
     */
    @GetMapping(path = "/{productId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<ProductResponse> findProductByIdAndRelations(@PathVariable Long productId) {
        return new DefaultResponse<>(productService.findProductByIdAndRelations(productId));
    }

    /**
     * Find all transactions by product id with pagination default response.
     *
     * @param productId the product id
     * @param tty
     * @param bth
     * @param prvct
     * @param dtt
     * @param trst
     * @param sz
     * @param pg
     * @param clm
     * @param dir
     * @return
     */
    /*
     * Metodo utilizado para listar todas las transacciones de un producto con
     * paginacion
     */
    // @GetMapping(path = "/{productId}/transactions", produces = {
    // MediaType.APPLICATION_JSON_VALUE })
    // public DefaultResponse
    // findAllTransactionsByProductIdWithPagination(@PathVariable Long productId,
    // @RequestParam(required = false) List<Long> tty,
    // @RequestParam(required = false) List<Long> bth,
    // @RequestParam(required = false) String prvct,
    // @RequestParam(required = false) String dtt,
    // @RequestParam(required = false) List<Long> trst,
    // // @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd")
    // // LocalDate inidt,
    // // @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd")
    // // LocalDate enddt,
    // @RequestParam int sz,
    // @RequestParam int pg,
    // @RequestParam(required = false) String clm,
    // @RequestParam(required = false) String dir) {
    // return new
    // DefaultResponse(transactionService.findAllTransactionsByProductIdWithPagination(productId,
    // tty, bth,
    // prvct, dtt, trst, sz, pg, clm, dir));
    // }

    /**
     * Find all transactions by product id default response.
     *
     * @param productId the product id
     * @return
     */
    /* Metodo utilizado para listar todas las transacciones de un producto */
    @GetMapping(path = "/{productId}/transactions", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Transaction>> findAllTransactionsByProductId(@PathVariable Long productId) {
        return new DefaultResponse<>(transactionService.findAllTransactionsByProductId(productId));
    }

    /**
     * Find transactions by id and product id default response.
     *
     * @param productId     the product id
     * @param transactionId the transaction id
     * @return
     */
    /* Metodo para obtener una transaccion de un producto por medio de su id */
    @GetMapping(path = "/{productId}/transactions/{transactionId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> findTransactionsByIdAndProductId(@PathVariable Long productId,
            @PathVariable Long transactionId) {
        return new DefaultResponse<>(transactionService.findTransactionsByIdAndProductId(productId, transactionId));
    }

    /**
     * Find all batches with inventory by product default response.
     *
     * @param productId the product id
     * @return
     */
    /*
     * Metodo utilizado para listar todas las batches de un producto con su
     * inventario
     */
    @GetMapping(path = "/{productId}/batches", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Batche>> findAllBatchesWithInventoryByProduct(@PathVariable Long productId) {
        return new DefaultResponse<>(batcheService.findAllBatchesByProductAndInventory(productId));
    }

    /**
     * Find all batches by product default response.
     *
     * @param productId  the product id
     * @param allBatches
     * @return
     */
    /*
     * Metodo utilizado para listar todas las batches de un producto sin su
     * inventario
     */
    @GetMapping(path = "/{productId}/batches", params = "allBatches", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Batche>> findAllBatchesByProduct(@PathVariable Long productId,
            @RequestParam boolean allBatches) {
        return new DefaultResponse<>(batcheService.findAllBatchesByProductDetails(productId, allBatches));
    }

    /**
     * Find batche by id and product default response.
     *
     * @param productId the product id
     * @param batcheId  the batche id
     * @return
     */
    /* Metodo para obtener una batch de un producto por medio de su id */
    @GetMapping(path = "/{productId}/batches/{batcheId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Batche> findBatcheByIdAndProduct(@PathVariable Long productId, @PathVariable Long batcheId) {
        return new DefaultResponse<>(batcheService.findBatcheByIdAndProduct(productId, batcheId));
    }

    // Metodos POST

    /**
     * Create product default response.
     *
     * @param productRequest the product info request
     * @return
     */
    /* Metodo para registrar un nuevo producto */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Product> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        return new DefaultResponse<>(productService.createProduct(productRequest));
    }

    /**
     * Create a product transaction
     *
     * @param transactionRequest the transaction info request
     * @param productId          the product id
     * @return the transaction created
     */
    /* Metodo para registrar una nueva transaccion de un producto */
    @PostMapping(path = "/{productId}/transactions", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> createProductTransaction(@Valid TransactionRequest transactionRequest,
            @PathVariable Long productId) {
        return new DefaultResponse<>(transactionService.createTransaction(transactionRequest, productId));
    }

    /**
     * Create product batche default response.
     *
     * @param batcheRequest the batche info request
     * @param productId     the product id
     * @return the batche created
     */
    /* Metodo para registrar una nueva batche de un producto */
    @PostMapping(path = "/{productId}/batches", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Batche> createProductBatche(@Valid @RequestBody BatcheRequest batcheRequest,
            @PathVariable Long productId) {
        return new DefaultResponse<>(batcheService.createBatcheProduct(batcheRequest, productId));
    }

    /**
     * Create product block default response.
     *
     * @param meta the meta info request
     * @return the block created
     */
    /* Metodo para registrar un nuevo bloque de un producto */
    @PostMapping(path = "/blocks", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Product> createProductBlock(@Valid @RequestBody Meta meta) {
        return new DefaultResponse<>(productService.createProductBlock(meta));
    }

    // Metodos PUT

    /**
     * Update a product
     *
     * @param productRequest the product info request
     * @param productId      the product id
     * @return the product updated
     */
    /* Metodo para actualizar un producto existente por su Id */
    @PutMapping(path = "/{productId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Product> updateProduct(@Valid @RequestBody ProductRequest productRequest,
            @PathVariable Long productId) {
        return new DefaultResponse<>(productService.updateProduct(productRequest, productId));
    }

    // Metodos PATCH

    /**
     * Update product status default response.
     *
     * @param productId the product id
     * @return the product status updated
     */
    /* Metodo para actualizar el estado de un producto existente por su Id */
    @PatchMapping(path = "/{productId}/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Product> updateStatusProduct(@PathVariable Long productId) {
        return new DefaultResponse<>(productService.updateStatusProduct(productId));
    }

    /**
     * Upload evidence url product transaction default response.
     *
     * @param productId     the product id
     * @param transactionId the transaction id
     * @param file          the file
     * @return the product transaction uploaded
     */
    /*
     * Metodo para subir la evidencia url de un producto por medio de su Id y Id de
     * la transaccion
     */
    @PatchMapping(path = "/{productId}/transactions/{transactionId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Transaction> uploadEvidenceUrlProductTransaction(@PathVariable Long productId,
            @PathVariable Long transactionId,
            @RequestParam MultipartFile file) {
        return new DefaultResponse<>(
                transactionService.uploadEvidenceUrlProductTransaction(productId, transactionId, file));
    }

    // Metodos DELETE

    @DeleteMapping(path = "/{productId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Product> deleteProductById(@PathVariable Long productId) {
        return new DefaultResponse<>(productService.deleteProductById(productId));
    }

}
