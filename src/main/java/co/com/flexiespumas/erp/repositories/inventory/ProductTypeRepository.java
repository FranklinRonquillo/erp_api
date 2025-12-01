package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductTypeRepository extends JpaRepository<ProductType, Long> {
    List<ProductType> findAllByIsActiveTrue();

    Optional<ProductType> findByIdAndIsActiveTrue(Long productTypeId);

    Optional<ProductType> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT pt.* FROM product_types pt INNER JOIN product_product_types ppt ON pt.id = ppt.product_type_id WHERE pt.id=:productTypeId", nativeQuery = true)
    Optional<ProductType> verifyUsingProductType(Long productTypeId);
}
