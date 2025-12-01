package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.ProductType;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.inventory.ProductTypeRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProductTypeService {

    @Autowired
    private ProductTypeRepository productTypeRepository;

    public List<ProductType> findAllActiveProductTypes() {
        return productTypeRepository.findAllByIsActiveTrue();
    }

    public ProductType findProductTypeById(Long productTypeId) {
        Optional<ProductType> optional = productTypeRepository.findByIdAndIsActiveTrue(productTypeId);
        if (optional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The product type was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    public ProductType createProductType(NameRequest nameRequest) {
        Optional<ProductType> optional = productTypeRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!optional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PTY01", "Request exception",
                    Collections.singletonList("The product type " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ProductType productType = new ProductType();
        productType.setName(nameRequest.getName());
        productType.setActive(true);
        productTypeRepository.save(productType);
        return productType;
    }

    public ProductType updateProductType(NameRequest updateNameRequest, Long productTypeId) {
        ProductType productType = this.findProductTypeById(productTypeId);
        if (!updateNameRequest.getName().equals(productType.getName())) {
            Optional<ProductType> optional = productTypeRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!optional.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PTY01", "Request exception",
                        Collections.singletonList("The product type " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            productType.setName(updateNameRequest.getName());
            productTypeRepository.save(productType);
        }
        return productType;
    }

    public ProductType deleteProductTypeById(Long productTypeId) {
        ProductType productType = this.findProductTypeById(productTypeId);
        if (verifyUsingProductType(productTypeId)) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PTY02", "Request exception",
                    Collections.singletonList("The product type cannot be deleted, it has assigned products"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        productType.setActive(false);
        productTypeRepository.save(productType);
        return productType;
    }

    public boolean verifyUsingProductType(Long productTypeId){
        Optional<ProductType> optional = productTypeRepository.verifyUsingProductType(productTypeId);
        return !optional.isEmpty();
    }
}
