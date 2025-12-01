package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProduct;
import co.com.flexiespumas.erp.entities.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManufactOrderProdRepository extends JpaRepository<ManufactOrderProduct, Long> {
    List<ManufactOrderProduct> findAllByManufactOrder(ManufactOrder manufactOrder);

    Optional<ManufactOrderProduct> findByManufactOrderAndProduct(ManufactOrder manufactOrder, Product product);

    Optional<ManufactOrderProduct> findByManufactOrderAndProductAndParentProduct(ManufactOrder manufactOrder, Product ingredient, Product product);

    List<ManufactOrderProduct> findAllByManufactOrderAndParentProductIsNotNull(ManufactOrder manufactOrder);

    List<ManufactOrderProduct> findByManufactOrder(ManufactOrder manufactOrder);

//    @Transactional
//    @Modifying(clearAutomatically = true)
//    @Query(value = "DELETE FROM manufacture_order_products " +
//            "WHERE manufacture_order_id =:manufactOrderId", nativeQuery = true)
//    void deleteAllManufactureOrderByManufactOrder(Long manufactOrderId);
//
//    void deleteAllByManufactOrder(ManufactOrder manufactOrder);
}
