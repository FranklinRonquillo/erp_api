package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.product.ProductProductType;
import co.com.flexiespumas.erp.entities.product.ProductType;
import co.com.flexiespumas.erp.repositories.inventory.ProdProductTypeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdProductTypeService {

    @Autowired
    private ProdProductTypeRepository prodProductTypeRepository;

    @Autowired
    private ProductTypeService productTypeService;
    public List<ProductProductType> findAllProdProductTypesByProduct(Product prod) {
        return prodProductTypeRepository.findAllByProductOrderByProductType_NameAsc(prod);
    }

    @Transactional
    public void createProdProductType(Long productTypeId, Product product) {
        ProductType productType = productTypeService.findProductTypeById(productTypeId);

        ProductProductType productProductType = new ProductProductType();
        productProductType.setProductType(productType);
        productProductType.setProduct(product);
        prodProductTypeRepository.save(productProductType);

    }

    @Transactional
    public void cleanProdProductTypesRelationships(Product product) {
        prodProductTypeRepository.cleanProdProductTypes(product.getId());
    }
}
