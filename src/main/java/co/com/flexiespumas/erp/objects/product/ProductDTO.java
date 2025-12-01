package co.com.flexiespumas.erp.objects.product;

import co.com.flexiespumas.erp.entities.product.Brand;
import co.com.flexiespumas.erp.entities.product.MeasureUnit;
import co.com.flexiespumas.erp.entities.product.ProductStatus;
import co.com.flexiespumas.erp.objects.Meta;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDTO {
    private Long id;
    private String name;
    private String sku;
    private Integer minStock;
    private Brand brand;
    private MeasureUnit measureUnit;
    private ProductStatus productStatus;
    private Integer quantity;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private Meta meta;

    // public ProductDTO(Product product) {
    // this.id = product.getId();
    // this.name = product.getName();
    // this.sku = product.getSku();
    // this.minStock = product.getMinStock();
    // this.brand = product.getBrand();
    // this.measureUnit = product.getMeasureUnit();
    // this.productStatus = product.getProductStatus();
    // this.quantity = product.getQuantity();
    // this.createAt = product.getCreateAt();
    // this.meta = product.getMeta();
    // }
}
