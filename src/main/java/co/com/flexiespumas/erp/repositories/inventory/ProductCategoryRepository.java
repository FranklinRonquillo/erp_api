package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.Category;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.product.ProductCategory;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
    List<ProductCategory> findProductCategoryByCategory(Category category);

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM product_categories " +
            "WHERE product_id=:id", nativeQuery = true)
    void cleanProductCategories(Long id);

    List<ProductCategory> findAllByProduct(Product product);

    List<ProductCategory> findAllByProductOrderByCategory_NameAsc(Product product);
}
