package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.product.ProductProductType;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProdProductTypeRepository extends JpaRepository<ProductProductType, Long> {
    List<ProductProductType> findAllByProductOrderByProductType_NameAsc(Product prod);

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM product_product_types " +
            "WHERE product_id=:id", nativeQuery = true)
    void cleanProdProductTypes(Long id);
}
