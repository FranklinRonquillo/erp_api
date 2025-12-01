package co.com.flexiespumas.erp.repositories;

import co.com.flexiespumas.erp.entities.UserRecovery;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRecoveryRepository extends JpaRepository<UserRecovery, Long> {

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "DELETE FROM user_recovery " +
            "WHERE email=:email", nativeQuery = true)
    void deletePasswordRecoveryByEmail(String email);

    Optional<UserRecovery> findByEmailIgnoreCase(String email);
}
