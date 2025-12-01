package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductStatusRepository extends JpaRepository<ProductStatus, Long> {
    Optional<ProductStatus> findByNameEqualsIgnoreCase(String name);

//    Optional<ProductStatus> deleteByName(String name);
}
