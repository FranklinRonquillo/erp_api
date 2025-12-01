package co.com.flexiespumas.erp.responses.product;

import co.com.flexiespumas.erp.responses.utils.MasterTableResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductResponseDet {
    private Long id;
    private String name;
    private String sku;
    private int minStock;
    private MasterTableResponse brand;
    private MasterTableResponse measureUnit;
    private MasterTableResponse productStatus;
    private int quantity;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private List<MasterTableResponse> tags;
    private List<MasterTableResponse> categories;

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

    public int getMinStock() {
        return minStock;
    }

    public void setMinStock(int minStock) {
        this.minStock = minStock;
    }

    public MasterTableResponse getBrand() {
        return brand;
    }

    public void setBrand(MasterTableResponse brand) {
        this.brand = brand;
    }

    public MasterTableResponse getMeasureUnit() {
        return measureUnit;
    }

    public void setMeasureUnit(MasterTableResponse measureUnit) {
        this.measureUnit = measureUnit;
    }

    public MasterTableResponse getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(MasterTableResponse productStatus) {
        this.productStatus = productStatus;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public List<MasterTableResponse> getTags() {
        return tags;
    }

    public void setTags(List<MasterTableResponse> tags) {
        this.tags = tags;
    }

    public List<MasterTableResponse> getCategories() {
        return categories;
    }

    public void setCategories(List<MasterTableResponse> categories) {
        this.categories = categories;
    }
}
