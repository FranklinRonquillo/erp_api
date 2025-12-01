package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.transaction.Transaction;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

//    Integer sumByQuantityWhereTransactionstatus_Id(Long purchaseId, Long sellId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE products p SET quantity =(select (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=1) - " +
            "(select case when (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=2) is null " +
            "then 0 " +
            "else (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=2) " +
            "end)) " +
            "WHERE p.id=:productId", nativeQuery = true)
    void updateQuantityProductByTransaction(Long productId);


    @Query(value = "select case when (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=1) is null " +
            "then 0 " +
            "else (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=1) " +
            "end", nativeQuery = true)
    Long calculateEntryProductInTransaction(Long productId);

    @Query(value = "select case when (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=2) is null " +
            "then 0 " +
            "else (select SUM(t.quantity) from transactions t " +
            "INNER JOIN batches b ON b.id=t.batch_id " +
            "WHERE b.product_id=:productId AND t.transaction_type_id=2) " +
            "end", nativeQuery = true)
    Long calculateOutputProductInTransaction(Long productId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE products SET product_status_id =:productStatusId " +
            "WHERE id=:productId", nativeQuery = true)
    void updateProductStatusRestock(Long productId, Long productStatusId);

    @Query(value = "SELECT t.* FROM transactions t " +
            "INNER JOIN batches b ON  b.id=t.batch_id " +
            "INNER JOIN  products p ON p.id=b.product_id " +
            "WHERE p.id=:productId", nativeQuery = true)
    List<Transaction> findAllTransactionsByProductId(Long productId);

    @Query(value = "SELECT DISTINCT t.* FROM transactions t " +
            " JOIN batches b ON  b.id=t.batch_id " +
            " JOIN  products p ON p.id=b.product_id " +
            "LEFT JOIN providers pr  ON pr.id=t.provider_id " +
            "LEFT JOIN clients cl ON cl.id=t.client_id " +
            "WHERE " +
            "CASE WHEN :transTypeSize = '0' THEN true  ELSE t.transaction_type_id IN (:transactionTypes) END " +
            "AND CASE WHEN :batcheSize = '0' THEN true  ELSE t.batch_id IN (:batches) END " +
            "AND CASE WHEN :transStatusSize = '0' THEN true  ELSE t.transaction_status_id IN (:transactionStatus) END " +
            "AND (upper(pr.name) like upper(coalesce('%'||cast(:providerOrClient as text)||'%', upper(pr.name))) " +
            "OR upper(cl.name) like upper(coalesce('%'||cast(:providerOrClient as text)||'%', upper(cl.name))) OR true) " +
            "AND p.id=:productId " +
            "AND CASE WHEN :validateDate = '0' THEN true ELSE t.create_at BETWEEN :initialDate AND :endDate END"
            , nativeQuery = true)
    Page<Transaction> findAllTransactionsByProductIdWithPaginationFilters(Long productId, int transTypeSize, List<Long> transactionTypes,
                                                                          int batcheSize, List<Long> batches, String providerOrClient,
                                                                          int validateDate, LocalDate initialDate, LocalDate endDate,
                                                                          int transStatusSize, List<Long> transactionStatus,
                                                                          Pageable page);

    @Query(value = "SELECT t.* FROM transactions t " +
            "INNER JOIN batches b ON  b.id=t.batch_id " +
            "INNER JOIN  products p ON p.id=b.product_id " +
            "WHERE p.id=:productId and t.id=:transactionId", nativeQuery = true)
    Optional<Transaction> findTransactionsByIdAndProductId(Long productId, Long transactionId);

//    List<Transaction> findAllByManufactOrder(ManufactOrder manufactOrder);

    List<Transaction> findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_Id(ManufactOrder manufactOrder, long l, long l1);

    List<Transaction> findAllByManufactOrderAndTransactionStatus_IdAndTransactionType_IdAndBatche_Product(ManufactOrder manufactOrder, long l, long l1, Product ingredient);
}
