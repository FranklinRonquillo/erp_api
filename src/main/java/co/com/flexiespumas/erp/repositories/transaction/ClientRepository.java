package co.com.flexiespumas.erp.repositories.transaction;

import co.com.flexiespumas.erp.entities.transaction.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByNameEqualsIgnoreCaseAndIsActiveTrue(String name);

    @Query(value = "SELECT c.* FROM clients c INNER JOIN transactions t " +
            "ON c.id = t.client_id WHERE c.id=:clientId", nativeQuery = true)
    Optional<Client> verifyUsingClient(Long clientId);

    List<Client> findAllByIsActiveTrue();

    Optional<Client> findByIdAndIsActiveTrue(Long clientId);
}
