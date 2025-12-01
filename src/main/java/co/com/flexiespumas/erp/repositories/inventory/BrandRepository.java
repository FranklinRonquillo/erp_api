package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    Optional<Brand> findByNameEqualsIgnoreCase(String name);

    List<Brand> findAllByIsActiveTrue();

    @Query(value = "SELECT b.* FROM brands b INNER JOIN products p ON b.id = p.brand_id WHERE b.id=:brandId", nativeQuery = true)
    Optional<Brand> verifyUsingBrand(Long brandId);

    Optional<Brand> findByIdAndIsActiveTrue(Long id);
}
