package co.com.flexiespumas.erp.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.com.flexiespumas.erp.entities.user.Tag;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, Long> {
    @Query(value = """
            SELECT * FROM tags
            WHERE :name IS NULL OR name ILIKE CONCAT('%', :name, '%')
            """, nativeQuery = true)
    List<Tag> findAll(@Param("name") String name);

    boolean existsByNameIgnoreCase(String name);
}
