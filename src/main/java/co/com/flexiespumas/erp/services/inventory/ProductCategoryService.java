package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.Category;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.product.ProductCategory;
import co.com.flexiespumas.erp.repositories.inventory.ProductCategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductCategoryService {

    @Autowired
    ProductCategoryRepository productCategoryRepository;

    @Autowired
    CategoryService categoryService;


    public List<ProductCategory> findProductCategoryByCategory(Category category) {
        return productCategoryRepository.findProductCategoryByCategory(category);
    }

    @Transactional
    public ProductCategory createProductCategory(Long categoryId, Product product){
        Category category = categoryService.findCategoryById(categoryId);
        ProductCategory productCategory = new ProductCategory();

        productCategory.setCategory(category);
        productCategory.setProduct(product);

        productCategoryRepository.save(productCategory);
        return productCategory;
    }

    public List<ProductCategory> findAllProductCategoriesByProduct(Product product){
        return productCategoryRepository.findAllByProductOrderByCategory_NameAsc(product);
    }

    @Transactional
    public void cleanProductCategoryRelationship(Product product) {
        productCategoryRepository.cleanProductCategories(product.getId());
    }
}
