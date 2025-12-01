package co.com.flexiespumas.erp.repositories.inventory;

import co.com.flexiespumas.erp.entities.product.Brand;
import co.com.flexiespumas.erp.entities.product.MeasureUnit;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.objects.Meta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByBrand(Brand brand);

    List<Product> findProductsByMeasureUnit(MeasureUnit measureUnit);

    Optional<Product> findByNameEqualsIgnoreCase(String name);

    Optional<Product> findBySku(String sku);

    Optional<Product> findBySkuEqualsIgnoreCase(String name);

    Optional<Product> findByNameEqualsIgnoreCaseAndBrandAndMeasureUnit(String name, Brand brand, MeasureUnit measureUnit);

    Optional<Product> findByIdAndProductStatus_IdIsNot(Long productId, long l);

    @Query(value = "SELECT DISTINCT p.* " +
            "FROM products p " +
            "LEFT JOIN product_categories pc ON p.id = pc.product_id " +
            "LEFT JOIN product_tags pt ON p.id = pt.product_id " +
            "LEFT JOIN product_product_types ppt ON p.id = ppt.product_id " +
            "WHERE " +
//            "CASE WHEN :prodStatusSize = '0' THEN p.product_status_id = p.product_status_id  ELSE p.product_status_id IN (:prodStatus) END " +
            "CASE WHEN :prodStatusSize = '0' THEN true ELSE p.product_status_id IN (:prodStatus) END " +
//            "AND CASE WHEN  :brandSize = '0' THEN p.brand_id  = p.brand_id  ELSE p.brand_id  IN (:brands) END " +
            "AND CASE WHEN  :brandSize = '0' THEN true ELSE p.brand_id  IN (:brands) END " +
//            "AND CASE WHEN  :categorySize = '0' THEN p.id = p.id  ELSE  pc.category_id IN (:categories) END " +
            "AND CASE WHEN  :categorySize = '0' THEN true ELSE  pc.category_id IN (:categories) END " +
//            "AND CASE WHEN  :tagSize = '0' THEN p.id = p.id  ELSE  pt.tag_id  IN (:tags) END " +
            "AND CASE WHEN  :tagSize = '0' THEN true  ELSE  pt.tag_id  IN (:tags) END " +
            "AND CASE WHEN  :productTypesize = '0' THEN true ELSE  ppt.product_type_id IN (:productTypes) END " +
            "AND upper(p.name) LIKE upper(coalesce('%'||cast(:name AS text)||'%', upper(p.name))) " +
            "AND upper(p.sku) LIKE upper(coalesce('%'||cast(:sku AS text)||'%', upper(p.sku)))"
            , nativeQuery = true)
    Page<Product> findAllProductsWithPaginationFilters(int prodStatusSize, List<Long> prodStatus, String sku, int categorySize,
                                                       List<Long> categories, int tagSize, List<Long> tags, int brandSize,
                                                       List<Long> brands, int productTypesize, List<Long> productTypes, String name,
                                                       Pageable page);

    List<Product> findAllByProductStatus_IdIsNot(Long producStatusId);

    Optional<Product> findByMeta(Meta meta);

    Optional<Product> findByMetaAndSku(Meta meta, String sku);

//    @Query(value = "SELECT p.id, p.min_stock, p.name, p.sku, p.brand_id, p.measurement_unit_id, p.product_status_id, p.quantity, p.created_at, p.updated_at," +
//            "b.id as brand_id, b.name as brand_name, mu.id as measure_unit_id, mu.name as measure_unit_name, mu.abbr as measure_unit_abbr, " +
//            "ps.id as prod_status_id, ps.name as prod_status_name, " +
//            "t.id as tag_id, t.name as tag_name, c.id as category_id, c.name as category_name " +
//            "FROM products p " +
//            "INNER JOIN product_categories pc ON p.id = pc.product_id " +
//            "INNER JOIN categories c ON c.id = pc.category_id " +
//            "INNER JOIN product_tags pt ON p.id = pt.product_id " +
//            "INNER JOIN tags t ON t.id = pt.tag_id " +
//            "INNER JOIN measurement_units mu ON mu.id = p.measurement_unit_id " +
//            "INNER JOIN product_status ps ON ps.id = p.product_status_id " +
//            "INNER JOIN brands b ON b.id = p.brand_id " +
//            "WHERE " +
//            "CASE WHEN :prodStatusSize = '0' THEN p.product_status_id = p.product_status_id  ELSE p.product_status_id IN (:prodStatus) END " +
//            "AND CASE WHEN  :brandSize = '0' THEN p.brand_id  = p.brand_id  ELSE p.brand_id  IN (:brands) END " +
//            "AND CASE WHEN  :categorySize = '0' THEN p.id = p.id  ELSE  pc.category_id IN (:categories) END " +
//            "AND CASE WHEN  :tagSize = '0' THEN p.id = p.id  ELSE  pt.tag_id  IN (:tags) END " +
//            "AND upper(p.name) LIKE upper(coalesce('%'||cast(:name AS text)||'%', upper(p.name))) " +
//            "AND upper(p.sku) LIKE upper(coalesce('%'||cast(:sku AS text)||'%', upper(p.sku)))" , nativeQuery = true)
//    Page<Map<String, Object>> findAllProductsWithPaginationFilters(int prodStatusSize, List<Long> prodStatus, String sku, int categorySize,
//                                                                   List<Long> categories, int tagSize, List<Long> tags, int brandSize, List<Long> brands, String name,
//                                                                   Pageable page);


}
