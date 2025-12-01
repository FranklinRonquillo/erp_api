package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.ProductStatus;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.inventory.ProductStatusRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProductStatusService {

    @Autowired
    ProductStatusRepository productStatusRepository;

    public ProductStatus createProductStatus(NameRequest productStatusName) {
        Optional<ProductStatus> productStatusOptional = productStatusRepository.findByNameEqualsIgnoreCase(productStatusName.getName());
        if (!productStatusOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PST01", "Request exception",
                    Collections.singletonList("The ProductStatus " + productStatusName.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ProductStatus productStatus = new ProductStatus();
        productStatus.setName(productStatusName.getName());
        productStatusRepository.save(productStatus);
        return productStatus;
    }

    public List<ProductStatus> findAllProductStatus() {
        return productStatusRepository.findAll();
    }

    public ProductStatus findProductStatusById(Long id) {
        Optional<ProductStatus> productStatus = productStatusRepository.findById(id);
        if (productStatus.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The ProductStatus was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return productStatus.get();
    }

    public ProductStatus findProductStatusByName(String name) {
        Optional<ProductStatus> productStatus = productStatusRepository.findByNameEqualsIgnoreCase(name);
        if (productStatus.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR02", "NotFound exception",
                    Collections.singletonList("The ProductStatus "+name+" was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return productStatus.get();
    }

    public ProductStatus deleteProductStatusById(Long productStatusId) {
        ProductStatus productStatus = this.findProductStatusById(productStatusId);
        productStatusRepository.delete(productStatus);
        return productStatus;
    }

    public ProductStatus updateProductStatus(NameRequest updateNameRequest, Long productStatusId) {
        ProductStatus productStatus = this.findProductStatusById(productStatusId);
        if (!updateNameRequest.getName().equals(productStatus.getName())){
            Optional<ProductStatus> optionalNewProductStatus = productStatusRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!optionalNewProductStatus.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PST01", "Request exception",
                        Collections.singletonList("The ProductStatus " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            productStatus.setName(updateNameRequest.getName());
            productStatusRepository.save(productStatus);
        }
        return productStatus;
    }
}
