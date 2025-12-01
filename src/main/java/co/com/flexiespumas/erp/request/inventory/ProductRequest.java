package co.com.flexiespumas.erp.request.inventory;

import co.com.flexiespumas.erp.objects.Meta;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    @NotBlank(message = "The name cannot be empty or null")
    private String name;
    @NotBlank(message = "The sku cannot be empty or null")
    private String sku;
    @NotNull(message = "The reorderThreshold cannot be null")
    private int reorderThreshold;
    @NotNull(message = "The brandId cannot be null")
    private Long brandId;
    @NotNull(message = "The measureUnitId cannot be null")
    private Long measureUnitId;

    private List<Long> categoryId;
    private List<Long> tagId;
    private List<Long> productTypeId;
    @Valid
    private Meta meta;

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

    public int getReorderThreshold() {
        return reorderThreshold;
    }

    public void setReorderThreshold(int reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public Long getMeasureUnitId() {
        return measureUnitId;
    }

    public void setMeasureUnitId(Long measureUnitId) {
        this.measureUnitId = measureUnitId;
    }

    public List<Long> getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(List<Long> categoryId) {
        this.categoryId = categoryId;
    }

    public List<Long> getTagId() {
        return tagId;
    }

    public void setTagId(List<Long> tagId) {
        this.tagId = tagId;
    }

    public List<Long> getProductTypeId() {
        return productTypeId;
    }

    public void setProductTypeId(List<Long> productTypeId) {
        this.productTypeId = productTypeId;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }

}
