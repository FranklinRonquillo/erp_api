package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByNameEqualsIgnoreCase(String name);

    List<Category> findCategoryByParent(Category category);

    List<Category> findCategoryByParentIsNull();

    List<Category> findCategoryByParentIsNullAndIsActiveTrue();

    List<Category> findCategoryByParentAndIsActiveTrue(Category cat);

    @Query(value = "SELECT c.* FROM categories c INNER JOIN product_categories p ON c.id = p.category_id WHERE c.id=:categoryId", nativeQuery = true)
    Optional<Category> verifyUsingCategory(Long categoryId);

    Optional<Category> findByIdAndIsActiveTrue(Long id);
}
