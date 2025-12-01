package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.transaction.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionStatusRepository extends JpaRepository<TransactionStatus, Long> {
    Optional<TransactionStatus> findByNameEqualsIgnoreCase(String name);

    @Query(value = "SELECT ts.* FROM transaction_status ts INNER JOIN transactions t ON" +
            " ts.id = t.transaction_status_id WHERE ts.id=:transactionStatusId", nativeQuery = true)
    Optional<TransactionStatus> verifyUsingTransactionStatus(Long transactionStatusId);
}
