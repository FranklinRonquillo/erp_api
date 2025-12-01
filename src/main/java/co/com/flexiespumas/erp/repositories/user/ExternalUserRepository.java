package co.com.flexiespumas.erp.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.user.ExternalUser;

import java.util.Optional;

@Repository
public interface ExternalUserRepository extends JpaRepository<ExternalUser, Long> {

    @Query(value = """
            SELECT eu.*
            FROM external_users eu
            WHERE UPPER(UNACCENT(eu.username)) LIKE UPPER(UNACCENT(:username))
            GROUP BY eu.id
            """, nativeQuery = true)
    Optional<ExternalUser> findByUsername(String username);
}
