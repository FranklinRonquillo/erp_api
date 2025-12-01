package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderTransition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ManufactOrderTransitionRepository extends JpaRepository<ManufactOrderTransition, Long> {
    List<ManufactOrderTransition> findAllByManufactOrderOrderByCreatedAtAsc(ManufactOrder manufactOrder);

    List<ManufactOrderTransition> findTop2ByManufactOrderOrderByCreatedAtAsc(ManufactOrder manufactOrder);

    List<ManufactOrderTransition> findTop2ByManufactOrderOrderByCreatedAtDesc(ManufactOrder manufactOrder);

    List<ManufactOrderTransition> findTop1ByManufactOrderOrderByCreatedAtDesc(ManufactOrder manufactOrder);
}
