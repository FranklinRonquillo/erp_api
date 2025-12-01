package co.com.flexiespumas.erp.objects.manufactorder;

import co.com.flexiespumas.erp.entities.product.Brand;
import co.com.flexiespumas.erp.entities.product.MeasureUnit;
import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.entities.product.ProductStatus;
import co.com.flexiespumas.erp.objects.Meta;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MOProductDTO {
    private Long id;
    private String name;
    private String sku;
    private Integer minStock;
    private Brand brand;
    private MeasureUnit measureUnit;
    private ProductStatus productStatus;
    private Integer quantity;
    private Meta meta;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Integer getMinStock() {
        return minStock;
    }

    public void setMinStock(Integer minStock) {
        this.minStock = minStock;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public MeasureUnit getMeasureUnit() {
        return measureUnit;
    }

    public void setMeasureUnit(MeasureUnit measureUnit) {
        this.measureUnit = measureUnit;
    }

    public ProductStatus getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(ProductStatus productStatus) {
        this.productStatus = productStatus;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }

    public MOProductDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.sku = product.getSku();
        this.minStock = product.getMinStock();
        this.brand = product.getBrand();
        this.measureUnit = product.getMeasureUnit();
        this.productStatus = product.getProductStatus();
        this.quantity = product.getQuantity();
        this.meta = product.getMeta();
    }
}
