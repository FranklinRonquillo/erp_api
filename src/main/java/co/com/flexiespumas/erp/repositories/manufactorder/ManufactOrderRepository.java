package co.com.flexiespumas.erp.repositories.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ManufactOrderRepository extends JpaRepository<ManufactOrder, Long> {

//    @Query(value = "SELECT CASE " +
//            "WHEN :manufactOrderTypeId = '1' THEN " +
//            "(SELECT CASE " +
//            "WHEN " +
//            "(SELECT COUNT(mfp.*) FROM " +
//            "formula f " +
//            "INNER JOIN manufactured_products mfp ON f.id = mfp.formula_id " +
//            "WHERE mfp.product_id = :productId) = '0' " +
//            "THEN false ELSE true END)" +
//            "ELSE " +
//            "(SELECT CASE " +
//            "WHEN " +
//            "(SELECT COUNT(cfg.*) FROM " +
//            "cut_formula ct " +
//            "INNER JOIN cut_formula_group cfg on ct.id = cfg.cut_formula_id " +
//            "WHERE cfg.product_id = :productId) = '0'" +
//            "THEN false ELSE true END)" +
//            "END", nativeQuery = true)
//    boolean verifyExistFormulaManufacturedProductProductId(Long manufactOrderTypeId, Long productId);

    @Query(value = "SELECT CASE  " +
            "WHEN  " +
            "(SELECT CASE " +
            "WHEN  " +
            "(SELECT COUNT(mfp.*) FROM  formula f " +
            "INNER JOIN manufactured_products mfp ON f.id = mfp.formula_id " +
            "INNER JOIN formula_status fs on fs.id = f.formula_status_id " +
            "WHERE mfp.product_id = :productId and fs.id = 1) = '0'  " +
            "THEN '0' ELSE '1' END) = '0' " +
            "THEN  " +
            "(SELECT CASE  " +
            "WHEN  " +
            "(SELECT COUNT(cfg.*) FROM cut_formula ct  " +
            "INNER JOIN cut_formula_group cfg on ct.id = cfg.cut_formula_id " +
            "WHERE cfg.result_product_id = :productId) = '0' " +
            "THEN '0' ELSE '2' END) " +
            "else (SELECT CASE " +
            "WHEN  " +
            "(SELECT COUNT(mfp.*) FROM  formula f " +
            "INNER JOIN manufactured_products mfp ON f.id = mfp.formula_id " +
            "INNER JOIN formula_status fs on fs.id = f.formula_status_id " +
            "WHERE mfp.product_id = :productId and fs.id = 1) = '0'  " +
            "THEN '0' ELSE '1' END) " +
            "end;", nativeQuery = true)
    Long verifyExistFormulaManufacturedProductProductId(Long productId);

//    @Query(value = "SELECT DISTINCT mo.* FROM manufacture_orders mo " +
//            "LEFT JOIN manufacture_order_products mop on mo.id = mop.manufacture_order_id " +
//            "LEFT JOIN products p on mop.product_id = p.id " +
//            "WHERE " +
////            "CASE WHEN :manufactOrderStatusSize = '0' THEN mo.manufacture_order_status_id = mo.manufacture_order_status_id ELSE mo.manufacture_order_status_id IN (:manufactOrderStatus) END " +
//            "CASE WHEN :manufactOrderStatusSize = '0' THEN true ELSE mo.manufacture_order_status_id IN (:manufactOrderStatus) END " +
////            "AND CASE WHEN :manufactOrderTypeSize = '0' THEN mo.manufacture_order_type_id = mo.manufacture_order_type_id ELSE mo.manufacture_order_type_id IN (:manufactOrderType) END " +
//            "AND CASE WHEN :manufactOrderTypeSize = '0' THEN true ELSE mo.manufacture_order_type_id IN (:manufactOrderType) END " +
//            "AND  CASE WHEN :validCreateAt = '0' THEN true ELSE mo.created_at BETWEEN :initCreatedAt AND :endCreatedAt END "+
//            "AND  CASE WHEN :validExecutedAt = '0' THEN true ELSE mo.executed_at BETWEEN :initExecutedAt AND :endExecutedAt END "+
//            "AND  upper(p.name) LIKE upper(coalesce('%'||cast(:productName AS text)||'%', p.name)) "
//            , nativeQuery = true)
//    Page<ManufactOrder> findAllManufactOrdersWithPaginationFilters(int manufactOrderStatusSize, List<Long> manufactOrderStatus,
//                                                                   int validCreateAt, LocalDate initCreatedAt, LocalDate endCreatedAt,
//                                                                   int validExecutedAt, LocalDate initExecutedAt, LocalDate endExecutedAt,
//                                                                   int manufactOrderTypeSize, List<Long> manufactOrderType,
//                                                                   String productName,
//                                                                   Pageable page);

    @Query(value = "SELECT DISTINCT mo.* FROM manufacture_orders mo " +
            "LEFT JOIN manufacture_order_products mop on mo.id = mop.manufacture_order_id " +
            "LEFT JOIN formula f on mo.formula_id = f.id " +
            "LEFT JOIN manufactured_products mfp ON mfp.formula_id = f.id " +
            "LEFT JOIN cut_formula cf on cf.id = mo.cut_formula_id " +
            "LEFT JOIN cut_formula_group cfg on cf.id = cfg.cut_formula_id " +
            "LEFT JOIN products p ON (cfg.product_id = p.id OR mfp.product_id = p.id) "+
            "WHERE " +
            "CASE WHEN :manufactOrderStatusSize = '0' THEN true ELSE mo.manufacture_order_status_id IN (:manufactOrderStatus) END " +
            "AND CASE WHEN :manufactOrderTypeSize = '0' THEN true ELSE mo.manufacture_order_type_id IN (:manufactOrderType) END " +
            "AND  CASE WHEN :validCreateAt = '0' THEN true ELSE mo.created_at BETWEEN :initCreatedAt AND :endCreatedAt END "+
            "AND  CASE WHEN :validExecutedAt = '0' THEN true ELSE mo.executed_at BETWEEN :initExecutedAt AND :endExecutedAt END " +
            "AND  upper(p.name) LIKE upper(coalesce('%'||cast(:productName AS text)||'%', p.name))"
            , nativeQuery = true)
    Page<ManufactOrder> findAllManufactOrdersWithPaginationFilters(int manufactOrderStatusSize, List<Long> manufactOrderStatus,
                                                                   int validCreateAt, LocalDate initCreatedAt, LocalDate endCreatedAt,
                                                                   int validExecutedAt, LocalDate initExecutedAt, LocalDate endExecutedAt,
                                                                   int manufactOrderTypeSize, List<Long> manufactOrderType,
                                                                   String productName,
                                                                   Pageable page);

    @Query(value = "SELECT mo.* FROM manufacture_orders mo " +
            "LEFT JOIN manufacture_order_schedules mos ON mos.id = mo.manufacture_order_schedule_id " +
            "WHERE mo.id IN (SELECT DISTINCT mo.id FROM manufacture_orders mo " +
                        "LEFT JOIN manufacture_order_products mop on mo.id = mop.manufacture_order_id " +
                        "LEFT JOIN formula f on mo.formula_id = f.id " +
                        "LEFT JOIN manufactured_products mfp ON mfp.formula_id = f.id " +
                        "LEFT JOIN cut_formula cf on cf.id = mo.cut_formula_id " +
                        "LEFT JOIN cut_formula_group cfg on cf.id = cfg.cut_formula_id " +
                        "LEFT JOIN products p ON (cfg.product_id = p.id OR mfp.product_id = p.id) " +
                        "WHERE " +
                        "CASE WHEN :manufactOrderStatusSize = '0' THEN true ELSE mo.manufacture_order_status_id IN (:manufactOrderStatus) END " +
                        "AND CASE WHEN :manufactOrderTypeSize = '0' THEN true ELSE mo.manufacture_order_type_id IN (:manufactOrderType) END " +
                        "AND  CASE WHEN :validCreateAt = '0' THEN true ELSE mo.created_at BETWEEN :initCreatedAt AND :endCreatedAt END " +
                        "AND  CASE WHEN :validExecutedAt = '0' THEN true ELSE mo.executed_at BETWEEN :initExecutedAt AND :endExecutedAt END " +
                        "AND  CASE WHEN :validScheduledAt = '0' THEN true ELSE mos.starts_at BETWEEN :initScheduledAt AND :endScheduledAt END " +
                        "AND  CASE WHEN :id < 1 THEN true ELSE mo.id = :id END " +
                        "AND  upper(p.name) LIKE upper(coalesce('%'||cast(:productName AS text)||'%', p.name)) " +
                        "AND mo.manufacture_order_status_id != 5 " +
                        "AND mo.manufacture_order_type_id IN (:mOTypeValidate))"
            , nativeQuery = true)
    Page<ManufactOrder> findAllWorkersManufactOrderWithPaginationFilters(int manufactOrderStatusSize, List<Long> manufactOrderStatus,
                                                                         int validCreateAt, LocalDate initCreatedAt, LocalDate endCreatedAt,
                                                                         int validExecutedAt, LocalDate initExecutedAt, LocalDate endExecutedAt,
                                                                         int manufactOrderTypeSize, List<Long> manufactOrderType,
                                                                         String productName, Long id,
                                                                         int validScheduledAt, LocalDate initScheduledAt, LocalDate endScheduledAt,
                                                                         List<Long> mOTypeValidate,
                                                                         Pageable page);

    Optional<ManufactOrder> findByIdAndManufactOrderStatus_IdIsNot(Long id, Long statusId);


//    @Query(value = "SELECT CASE " +
//            "WHEN (SELECT COUNT(mfp.*) FROM manufacture_orders mo " +
//            "INNER JOIN formula f ON mo.formula_id = f.id " +
//            "INNER JOIN manufactured_products mfp ON f.id = mfp.formula_id " +
//            "WHERE mfp.product_id = :productId) = '0' " +
//            "THEN false ELSE true END", nativeQuery = true)
//    boolean verifyExistFormulaManufacturedProductProductId(Long productId);
}
