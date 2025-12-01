package co.com.flexiespumas.erp.repositories.masterusers;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface MasterUserRepository extends JpaRepository<MasterUser, Long> {

    @Query(value = """
            SELECT mu FROM MasterUser mu
            INNER JOIN MasterUserType mut ON mu.masterUserType = mut
            WHERE (UPPER(mu.email) = UPPER(:dataLogin)
            OR UPPER(mu.usernameCode) = UPPER(:dataLogin))
            AND mut.id = :userTypeId
            """)
    Optional<MasterUser> findByEmailIgnoreCaseOrUsernameCode(String dataLogin, Long userTypeId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE master_users
            SET
                token = CASE WHEN :mobileAccess = false THEN :token ELSE token END,
                mobile_token = CASE WHEN :mobileAccess = true THEN :token ELSE mobile_token END
            WHERE id = :userId
            """, nativeQuery = true)
    void updateTokenForSession(Long userId, String token, boolean mobileAccess);

    @Query("""
            SELECT mu FROM MasterUser mu
            WHERE mu.masterUserType.id = :userTypeId
              AND (LOWER(mu.email) = LOWER(:email)
                OR LOWER(mu.usernameCode) = LOWER(:email))
            """)
    Optional<MasterUser> findByEmailOrUsernameCodeIgnoreCaseAndUserType(String email, Long userTypeId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE master_users
            SET user_status_id = :userStatusId
            WHERE id = :userId
            AND master_user_type_id = :userTypeId
            """, nativeQuery = true)
    void updateStatusForValidMasterUser(Long userId, Long userTypeId, Long userStatusId);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE master_users
            SET check_code = NULL, code_requested_times = 0,
                expiration_code_date = NULL, request_attemps = 0
            WHERE id = :userId
            """, nativeQuery = true)
    void clearPasswordRequestAttemptsValidByMasterUserId(Long userId);

    @Query(value = """
            SELECT r.id
            FROM master_users mu
            INNER JOIN master_user_access mua ON mua.master_user_id = mu.id
            INNER JOIN roles r ON mua.role_id = r.id
            WHERE mu.id = :masterUserId
            AND mu.master_user_type_id = :userTypeId
            GROUP BY r.id
            """, nativeQuery = true)
    Long findRoleByMasterUserIdAndUserTypeId(Long masterUserId, Long userTypeId);

    @Query("""
            SELECT mu
            FROM MasterUser mu
            WHERE UPPER(mu.email) LIKE UPPER(:email)
            And mu.masterUserType != :masterUserType""")
    Optional<MasterUser> findByEmailAndMasterUserTypeIgnoreCase(String email, MasterUserType masterUserType);

    @Query("""
            SELECT mu
            FROM MasterUser mu
            WHERE mu.email = :email
            AND mu.masterUserType = :masterUserType""")
    Optional<MasterUser> findByEmailAndMasterUserType(String email, MasterUserType masterUserType);

    @Query("""
            SELECT mu
            FROM MasterUser mu
            WHERE UPPER(mu.email) LIKE UPPER(:email)
            AND mu.masterUserType = :masterUserType
            AND mu != :masterUser""")
    Optional<MasterUser> findByEmailIgnoreCase(String email, MasterUserType masterUserType, MasterUser masterUser);

    Optional<MasterUser> findByIdAndMasterUserType(Long id, MasterUserType masterUserType);

    List<MasterUser> findByIdIn(Set<Long> masterUserIds);
}

