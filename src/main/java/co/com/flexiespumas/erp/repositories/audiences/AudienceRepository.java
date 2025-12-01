package co.com.flexiespumas.erp.repositories.audiences;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.audience.Audience;
import co.com.flexiespumas.erp.entities.user.Role;

import java.util.Optional;

@Repository
public interface AudienceRepository extends JpaRepository<Audience, Long> {
    @Transactional
    @Modifying
    @Query(value = "DELETE FROM Audience a WHERE a.role = :role")
    void deleteByRole(Role role);

    Optional<Audience> findByRoleAndId(Role role, Long audienceId);
}
