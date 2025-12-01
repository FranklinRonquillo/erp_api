package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.product.Batche;
import co.com.flexiespumas.erp.entities.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BatcheRepository extends JpaRepository<Batche, Long> {
    Optional<Batche> findByCodeIgnoreCase(String code);

    List<Batche> findAllByProduct(Product product);

    Optional<Batche> findByIdAndProduct(Long batcheId, Product product);

    List<Batche> findAllByProductAndQuantityIsNotOrderByExpirationDateDesc(Product product, Long quantity);

    Optional<Batche> findByCodeIgnoreCaseAndProduct(String code, Product product);

    List<Batche> findAllByProductAndQuantityIsNot(Product product, Long l);
}
