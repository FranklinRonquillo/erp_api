package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.Brand;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.inventory.BrandRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.SuccessResponse;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class BrandService {

    @Autowired
    BrandRepository brandRepository;


    public Brand createBrand(NameRequest brandName) {
        Optional<Brand> brandOptional = brandRepository.findByNameEqualsIgnoreCase(brandName.getName());
        if (!brandOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BRA01", "Request exception",
                    Collections.singletonList("The brand " + brandName.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        Brand brand = new Brand();
        brand.setName(brandName.getName());
        brand.setActive(true);
        brandRepository.save(brand);
        return brand;
    }

    public List<Brand> findAllActiveBrands() {
        return brandRepository.findAllByIsActiveTrue();
    }

    public Brand findBrandById(Long id) {
        Optional<Brand> brand = brandRepository.findByIdAndIsActiveTrue(id);
        if (brand.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The brand was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return brand.get();
    }


    public Brand deleteBrandById(Long brandId) {
        Brand brand = this.findBrandById(brandId);

        if (verifyUsingBrand(brandId).isSuccess()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BRA02", "Request exception",
                    Collections.singletonList("The brand cannot be deleted, it has assigned users"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        brand.setActive(false);
        brandRepository.save(brand);
        return brand;
    }

    public Brand updateBrand(NameRequest updateNameRequest, Long brandId) {

        if (brandId == 1) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01BRA03", "Request exception",
                    Collections.singletonList("You do not have permissions to update this brand"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        Brand brand = this.findBrandById(brandId);

        if (!updateNameRequest.getName().equals(brand.getName())) {
            Optional<Brand> optionalNewBrand = brandRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!optionalNewBrand.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01BRA01", "Request exception",
                        Collections.singletonList("The brand " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            brand.setName(updateNameRequest.getName());
            brandRepository.save(brand);
        }
        return brand;
    }

    public SuccessResponse verifyUsingBrand(Long brandId) {
        Optional<Brand> brand = brandRepository.verifyUsingBrand(brandId);
        if (brand.isEmpty()) {
            return new SuccessResponse(false);
        }
        return new SuccessResponse(true);
    }
}
