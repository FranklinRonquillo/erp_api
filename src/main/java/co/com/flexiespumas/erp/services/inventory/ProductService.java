package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.*;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.objects.Meta;
import co.com.flexiespumas.erp.repositories.inventory.ProductRepository;
import co.com.flexiespumas.erp.request.inventory.ProductRequest;
import co.com.flexiespumas.erp.responses.product.ProductResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.PageResponse;
import co.com.flexiespumas.erp.services.UtilService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    ProductStatusService productStatusService;

    @Autowired
    BrandService brandService;

    @Autowired
    MeasureUnitService measureUnitService;

    @Autowired
    ProductCategoryService productCategoryService;

    @Autowired
    UtilService utilService;

    @Autowired
    private ProdProductTypeService prodProductTypeService;

    @Transactional
    public Product createProduct(ProductRequest productRequest) {
        String sku = productRequest.getSku().toUpperCase();
        Optional<Product> optionalProduct = productRepository.findBySku(sku);

        Brand brand = brandService.findBrandById(productRequest.getBrandId());
        MeasureUnit measureUnit = measureUnitService.findMeasureUnitById(productRequest.getMeasureUnitId());

        if (!optionalProduct.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO02", "Request exception",
                    Collections.singletonList("The sku " + productRequest.getSku() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        Optional<Product> optionalProductDetail = productRepository
                .findByNameEqualsIgnoreCaseAndBrandAndMeasureUnit(productRequest.getName(), brand, measureUnit);
        if (!optionalProductDetail.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO03", "Request exception",
                    Collections.singletonList("The product details already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        if (productRequest.getMeta() != null) {
            Optional<Product> optionalMeta = productRepository.findByMeta(productRequest.getMeta());
            if (!optionalMeta.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO05", "Request exception",
                        Collections.singletonList("The product meta already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
        }

        ProductStatus productStatus = productStatusService.findProductStatusById(3L);

        Product product = new Product();
        product.setName(productRequest.getName());
        product.setSku(sku);
        product.setProductStatus(productStatus);
        product.setMinStock(productRequest.getReorderThreshold());
        product.setBrand(brand);
        product.setMeasureUnit(measureUnit);
        product.setCreateAt(LocalDateTime.now());

        if (createRelationsProducts(productRequest, product)) {
            product.setMeta(productRequest.getMeta());
        }

        productRepository.save(product);
        return product;
    }

    // @Transactional
    // public void updateInfoProduct(Product product) {
    // productRepository.save(product);
    // }

    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    public List<ProductResponse> findAllProductsAndRelations() {
        List<Product> products = productRepository.findAll();
        List<ProductResponse> productListResponses = new ArrayList<>();
        if (!products.isEmpty()) {
            for (Product prod : products) {
                ProductResponse productResponse = new ProductResponse(prod);
                List<ProductCategory> productCategories = productCategoryService
                        .findAllProductCategoriesByProduct(prod);
                if (!productCategories.isEmpty()) {
                    List<Category> categories = new ArrayList<>();
                    for (ProductCategory prodCat : productCategories) {
                        categories.add(prodCat.getCategory());
                    }
                    productResponse.setCategories(categories);
                }
                productListResponses.add(productResponse);
            }
        }

        return productListResponses;
    }

    public PageResponse findAllProductsAndRelationsWithPagination(List<Long> productStatus, String sku,
            List<Long> categories, List<Long> tags,
            List<Long> brands, List<Long> productTypes, String productName, int sz, int pg, String clm, String dir) {
        /*
         * Se envia para paginacion la pagina a buscar PG y el tamaño de la pagina SZ
         */
        Pageable page = PageRequest.of(pg, sz);
        // if (!sort.isUnsorted()) {
        // sort = utilService.replaceColumNameForProductTable(sort);
        // page = PageRequest.of(pg, sz, sort);
        // }

        if (clm != null && dir != null) {
            String columName = utilService.replaceColumNameForProductTable(clm);
            Sort sort = utilService.replaceDirectionSort(columName, dir);
            page = PageRequest.of(pg, sz, sort);
        }

        /*
         * Se validan los campos para los filtros
         */
        int prodStatusSize = (productStatus == null ? 0 : productStatus.size());
        int categorySize = (categories == null ? 0 : categories.size());
        int tagSize = (tags == null ? 0 : tags.size());
        int brandSize = (brands == null ? 0 : brands.size());
        int productTypesize = (productTypes == null ? 0 : productTypes.size());

        Page<Product> products = productRepository.findAllProductsWithPaginationFilters(prodStatusSize, productStatus,
                sku, categorySize,
                categories, tagSize, tags, brandSize, brands, productTypesize, productTypes, productName, page);

        List<ProductResponse> productListResponses = new ArrayList<>();
        if (!products.isEmpty()) {
            for (Product prod : products) {
                productListResponses.add(this.fillProductRelations(prod));
            }
        }
        return this.fillPageProductResponse(products, productListResponses);
    }

    public ProductResponse findProductByIdAndRelations(Long productId) {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (optionalProduct.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The product was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return this.fillProductRelations(optionalProduct.get());
    }

    public Product findActiveProductById(Long productId) {
        Optional<Product> optionalProduct = productRepository.findByIdAndProductStatus_IdIsNot(productId, 2L);
        if (optionalProduct.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO01", "Request exception",
                    Collections.singletonList("Invalid transaction, the product was not found or is inactive"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalProduct.get();
    }

    public Product findProductById(Long productId) {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (optionalProduct.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "Request exception",
                    Collections.singletonList("The product was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalProduct.get();
    }

    public Product deleteProductById(Long productId) {
        Product product = this.findProductById(productId);
        ProductStatus productStatus = productStatusService.findProductStatusById(2L);
        product.setProductStatus(productStatus);
        productRepository.save(product);
        return product;
    }

    @Transactional
    public Product updateProduct(ProductRequest productRequest, Long productId) {
        Product product = this.findProductById(productId);
        String sku = productRequest.getSku().toUpperCase();

        if (!product.getSku().equals(sku)) {
            Optional<Product> optionalProduct = productRepository.findBySku(sku);
            if (!optionalProduct.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO02", "Request exception",
                        Collections.singletonList("The sku " + productRequest.getSku() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            product.setSku(sku);
        }

        Brand brand = brandService.findBrandById(productRequest.getBrandId());
        MeasureUnit measureUnit = measureUnitService.findMeasureUnitById(productRequest.getMeasureUnitId());

        if (!product.getName().equals(productRequest.getName()) || !product.getBrand().equals(brand)
                || !product.getMeasureUnit().equals(measureUnit)) {

            Optional<Product> optionalProductDetail = productRepository
                    .findByNameEqualsIgnoreCaseAndBrandAndMeasureUnit(productRequest.getName(),
                            brand, measureUnit);
            if (!optionalProductDetail.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO03", "Request exception",
                        Collections.singletonList("The product details already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            product.setName(productRequest.getName());
            product.setBrand(brand);
            product.setMeasureUnit(measureUnit);
        }
        product.setMinStock(productRequest.getReorderThreshold());

        productCategoryService.cleanProductCategoryRelationship(product);
        prodProductTypeService.cleanProdProductTypesRelationships(product);

        if (this.createRelationsProducts(productRequest, product)) {
            if (!productRequest.getMeta().equals(product.getMeta())) {
                Optional<Product> optional = productRepository.findByMeta(productRequest.getMeta());
                if (!optional.isEmpty()) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO05", "Request exception",
                            Collections.singletonList("The product meta already exist"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                product.setMeta(productRequest.getMeta());
            }
        }

        product.setUpdateAt(LocalDateTime.now());
        productRepository.save(product);

        return product;
    }

    @Transactional
    public boolean createRelationsProducts(ProductRequest productRequest, Product product) {
        /* Validamos si la categoria es un bloque */
        boolean validateCat = false;
        if (productRequest.getCategoryId() != null && productRequest.getCategoryId().size() > 0) {
            for (Long id : productRequest.getCategoryId()) {
                /* Cuando la categoria es un bloque debe de tener el meta obligatoriamente */
                if (id == 1 && productRequest.getMeta() == null) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01PRO04", "Request exception",
                            Collections.singletonList("The product meta cannot be empty or null"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                if (id == 1) {
                    validateCat = true;
                }
                productCategoryService.createProductCategory(id, product).getCategory();
            }
        }

        if (productRequest.getProductTypeId() != null && productRequest.getProductTypeId().size() > 0) {
            for (Long id : productRequest.getProductTypeId()) {
                prodProductTypeService.createProdProductType(id, product);
                if (id == 2) {
                    validateCat = true;
                }
            }
        }

        return validateCat;
    }

    public Product updateStatusProduct(Long productId) {
        Product product = this.findProductById(productId);

        ProductStatus productStatus;
        if (product.getProductStatus().getName().equalsIgnoreCase("Restock")
                && product.getQuantity() > product.getMinStock()) {
            productStatus = productStatusService.findProductStatusById(1L);
        } else if (!product.getProductStatus().getName().equalsIgnoreCase("Inactive")) {
            productStatus = productStatusService.findProductStatusById(2L);
        } else {
            if (product.getQuantity() <= product.getMinStock()) {
                productStatus = productStatusService.findProductStatusById(3L);
            } else {
                productStatus = productStatusService.findProductStatusById(1L);
            }
        }
        product.setProductStatus(productStatus);
        product.setUpdateAt(LocalDateTime.now());
        productRepository.save(product);

        return product;
    }

    /*
     * Metodo para llenar el response de paginacion
     */
    public PageResponse fillPageProductResponse(Page<Product> pageRequest, Object contentRequest) {

        PageResponse pageResponse = new PageResponse();
        pageResponse.setContent(contentRequest);
        pageResponse.setPageable(pageRequest.getPageable());
        pageResponse.setLast(pageRequest.isLast());
        pageResponse.setTotalPages(pageRequest.getTotalPages());
        pageResponse.setTotalElements(pageRequest.getTotalElements());
        pageResponse.setSize(pageRequest.getSize());
        pageResponse.setNumber(pageRequest.getNumber());
        pageResponse.setSort(pageRequest.getSort());
        pageResponse.setFirst(pageRequest.isFirst());
        pageResponse.setNumberOfElements(pageRequest.getNumberOfElements());
        pageResponse.setEmpty(pageRequest.isEmpty());

        return pageResponse;
    }

    public List<ProductResponse> findAllProductsActivesAndRelations() {

        List<Product> products = productRepository.findAllByProductStatus_IdIsNot(2L);
        List<ProductResponse> productListResponses = new ArrayList<>();
        for (Product prod : products) {
            productListResponses.add(this.fillProductRelations(prod));
        }

        return productListResponses;
    }

    public ProductResponse fillProductRelations(Product product) {

        ProductResponse productResponse = new ProductResponse(product);
        List<ProductCategory> productCategories = productCategoryService.findAllProductCategoriesByProduct(product);
        if (!productCategories.isEmpty()) {
            List<Category> categories = new ArrayList<>();
            for (ProductCategory prodCat : productCategories) {
                categories.add(prodCat.getCategory());
            }
            productResponse.setCategories(categories);
        }
        
        List<ProductProductType> prodProductTypeList = prodProductTypeService.findAllProdProductTypesByProduct(product);
        if (!prodProductTypeList.isEmpty()) {
            List<ProductType> types = new ArrayList<>();
            for (ProductProductType prodTypes : prodProductTypeList) {
                types.add(prodTypes.getProductType());
            }
            productResponse.setProductTypes(types);
        }

        return productResponse;
    }

    public Product findProductByMeta(Meta meta) {
        Optional<Product> optionalProduct = productRepository.findByMeta(meta);
        if (optionalProduct.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "Request exception",
                    Collections.singletonList("The product was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalProduct.get();
    }

    public Optional<Product> findOptionalProductByMeta(Meta meta) {
        return productRepository.findByMeta(meta);
    }

    @Transactional
    public Product createProductBlock(Meta meta) {

        String sku = "B" + meta.getWidth() + meta.getHeight() + meta.getDepth() + meta.getDensity();

        // Meta meta = new Meta();
        // meta.setWidth(cut.getWidth());
        // meta.setHeight(cut.getHeight());
        // meta.setDepth(cut.getDepth());
        // meta.setDensity(cut.getDensity());

        Optional<Product> optional = productRepository.findByMetaAndSku(meta, sku);
        if (optional.isEmpty()) {
            Product product = new Product();
            /*
             * El nombre del producto se crea por defecto como
             * "Lamina widthxheightxdepthxdensity" para la lamina creada
             */
            product.setName("Bloque " + meta.getWidth() + "x" + meta.getHeight() + "x" + meta.getDepth() + "x"
                    + meta.getDensity());
            /*
             * El sku se crea por defecto "Lwidthheightdepthdensity" donde la L al comienzo
             * hace la referencia a la lamiba
             */
            product.setSku(sku);
            /* Se crea por defecto con un minstock de 0 */
            product.setMinStock(0);
            product.setCreateAt(LocalDateTime.now());
            /* Se agrega por defecto la marca */
            product.setBrand(brandService.findBrandById(1L));
            /* Se agrega por defecto la unidad de medida */
            product.setMeasureUnit(measureUnitService.findMeasureUnitById(1L));
            /* Se crea por fecto como Restock */
            product.setProductStatus(productStatusService.findProductStatusById(1L));
            product.setMeta(meta);
            productRepository.save(product);
            /* Se le agrega la categoria lamina */
            productCategoryService.createProductCategory(1L, product);
            prodProductTypeService.createProdProductType(2L, product);
            return product;
        }

        return optional.get();
    }
}
