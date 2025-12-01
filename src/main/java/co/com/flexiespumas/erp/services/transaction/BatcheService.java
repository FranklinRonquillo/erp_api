package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.product.Batche;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.BatcheRepository;
import co.com.flexiespumas.erp.request.transaction.BatcheRequest;
import co.com.flexiespumas.erp.request.worker.ResultProductRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.inventory.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class BatcheService {

    @Autowired
    BatcheRepository batcheRepository;

    @Autowired
    ProductService productService;

    @Transactional
    public Batche createBatche(BatcheRequest batcheRequest) {
        String code = batcheRequest.getCode().toUpperCase();
        Optional<Batche> optionalBatche = batcheRepository.findByCodeIgnoreCase(code);
        if (!optionalBatche.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT01", "Request exception",
                    Collections.singletonList("The batche code " + code + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        Batche batche = new Batche();
        batche.setCode(batcheRequest.getCode());
        if (LocalDateTime.now().isAfter(batcheRequest.getExpirationDate().atStartOfDay().plusDays(1))) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT02", "Request exception",
                    Collections.singletonList("The expirationDate " + batcheRequest.getExpirationDate()
                            + " is not valid date, please verify"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        batche.setExpirationDate(batcheRequest.getExpirationDate());
        batche.setQuantity(batcheRequest.getQuantity());
        batche.setCreatedAt(LocalDateTime.now());
        batcheRepository.save(batche);
        return batche;
    }

    @Transactional
    public Batche createBatcheProduct(BatcheRequest batcheRequest, Long productId) {
        String code = batcheRequest.getCode().toUpperCase();

        Optional<Batche> optionalBatche = batcheRepository.findByCodeIgnoreCase(code);
        if (optionalBatche.isPresent()) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01BAT01", "Request exception",
                            Collections.singletonList("The batche code " + code + " already exist"))));
        }

        Batche batche = new Batche();
        batche.setCode(code);

        if (LocalDateTime.now().isAfter(batcheRequest.getExpirationDate().atStartOfDay().plusDays(1))) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01BAT02", "Request exception",
                            Collections.singletonList("The expirationDate " + batcheRequest.getExpirationDate()
                                    + " is not valid date, please verify"))));
        }

        batche.setExpirationDate(batcheRequest.getExpirationDate());
        batche.setQuantity(batcheRequest.getQuantity());
        batche.setCreatedAt(LocalDateTime.now());

        Product product = productService.findProductById(productId);
        batche.setProduct(product);

        batcheRepository.save(batche);
        return batche;
    }

    public List<Batche> findAllBatches() {
        return batcheRepository.findAll();
    }

    public List<Batche> findAllBatchesByProductDetails(Long productId, boolean allBatches) {
        Product product = productService.findProductById(productId);
        List<Batche> batches = new ArrayList<>();
        if (allBatches) {
            batches = batcheRepository.findAllByProduct(product);
        } else {
            batches = this.findAllBatchesByProductAndInventory(productId);
        }
        return batches;
    }

    public List<Batche> findAllBatchesByProductAndInventory(Long productId) {
        Product product = productService.findProductById(productId);
        return batcheRepository.findAllByProductAndQuantityIsNot(product, 0L);
    }

    public Batche findBatcheById(Long batcheId) {
        Optional<Batche> optionalBatche = batcheRepository.findById(batcheId);
        if (optionalBatche.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The batche was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalBatche.get();
    }

    // @Transactional
    public Batche findBatcheByCodeAndProduct(String code, Long productId) {
        Product product = productService.findActiveProductById(productId);
        Optional<Batche> optionalBatche = batcheRepository.findByCodeIgnoreCaseAndProduct(code, product);
        if (optionalBatche.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT03", "Request exception",
                    Collections.singletonList(
                            "The batche was not found, verify the batcheCode exist or the product is associated with the batcheCode"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalBatche.get();
    }

    public Batche updateBatche(BatcheRequest batcheRequest, Long batcheId) {
        String code = batcheRequest.getCode().toUpperCase();
        Batche batche = this.findBatcheById(batcheId);
        if (!batche.getCode().equals(code)) {
            Optional<Batche> optionalBatche = batcheRepository.findByCodeIgnoreCase(code);
            if (!optionalBatche.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT01", "Request exception",
                        Collections.singletonList("The batche code " + code + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            batche.setCode(code);
        }
        if (!batche.getExpirationDate().equals(batcheRequest.getExpirationDate())) {
            if (LocalDateTime.now().isAfter(batcheRequest.getExpirationDate().atStartOfDay().plusDays(1))) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT02", "Request exception",
                        Collections.singletonList("The expirationDate " + batcheRequest.getExpirationDate()
                                + " is not valid date, please verify"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            batche.setExpirationDate(batcheRequest.getExpirationDate());
        }
        batche.setUpdatedAt(LocalDateTime.now());
        batcheRepository.save(batche);
        return batche;
    }

    public Batche findBatcheByIdAndProduct(Long productId, Long batcheId) {
        Product product = productService.findProductById(productId);
        Optional<Batche> optionalBatche = batcheRepository.findByIdAndProduct(batcheId, product);
        if (optionalBatche.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT04", "Request exception",
                    Collections.singletonList("The batche was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalBatche.get();
    }

    @Transactional
    public void updateInfoBatche(Batche batche) {
        batcheRepository.save(batche);
    }

    public List<Batche> findAllBatcheProductsWithInventory(Product product) {
        return batcheRepository.findAllByProductAndQuantityIsNotOrderByExpirationDateDesc(product, 0L);
    }

    @Transactional
    public void updateInfoBatches(List<Batche> batcheList) {
        batcheRepository.saveAll(batcheList);
    }

    @Transactional
    public Batche createManufacturedProductBatche(ResultProductRequest resProd) {
        // Product product =
        // productService.findActiveProductById(resProd.getProductId());
        Product product = productService.findProductById(resProd.getProductId());
        Optional<Batche> optional = batcheRepository.findByCodeIgnoreCaseAndProduct(resProd.getBatcheCode(), product);
        if (optional.isEmpty()) {
            Batche batche = new Batche();
            batche.setCode(resProd.getBatcheCode());
            if (LocalDateTime.now().isAfter(resProd.getExpirationBatcheDate().atStartOfDay().plusDays(1))) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01BAT02", "Request exception",
                        Collections.singletonList("The expirationDate " + resProd.getExpirationBatcheDate()
                                + " is not valid date, please verify"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            batche.setExpirationDate(resProd.getExpirationBatcheDate());
            batche.setCreatedAt(LocalDateTime.now());
            batche.setQuantity(resProd.getQuantity());

            batche.setProduct(product);
            batcheRepository.save(batche);
            return batche;
        } else {
            optional.get().setQuantity(optional.get().getQuantity() + resProd.getQuantity());
            batcheRepository.save(optional.get());
        }
        return optional.get();
    }
}
