package co.com.flexiespumas.erp.objects.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProdStatus;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProduct;
import co.com.flexiespumas.erp.entities.product.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ManufactOrderProductDTO {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ManufactOrder getManufactOrder() {
        return manufactOrder;
    }

    public void setManufactOrder(ManufactOrder manufactOrder) {
        this.manufactOrder = manufactOrder;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public MOProductDTO getPreviousProduct() {
        return previousProduct;
    }

    public void setPreviousProduct(MOProductDTO previousProduct) {
        this.previousProduct = previousProduct;
    }

    public ManufactOrder getManufactFrom() {
        return manufactFrom;
    }

    public void setManufactFrom(ManufactOrder manufactFrom) {
        this.manufactFrom = manufactFrom;
    }

    public boolean isManufactFromChange() {
        return manufactFromChange;
    }

    public void setManufactFromChange(boolean manufactFromChange) {
        this.manufactFromChange = manufactFromChange;
    }

    public ManufactOrderProdStatus getManufactOrderProdStatus() {
        return manufactOrderProdStatus;
    }

    public void setManufactOrderProdStatus(ManufactOrderProdStatus manufactOrderProdStatus) {
        this.manufactOrderProdStatus = manufactOrderProdStatus;
    }

    public ManufactOrderProdStatus getManufactOrderPreviousProdStatus() {
        return manufactOrderPreviousProdStatus;
    }

    public void setManufactOrderPreviousProdStatus(ManufactOrderProdStatus manufactOrderPreviousProdStatus) {
        this.manufactOrderPreviousProdStatus = manufactOrderPreviousProdStatus;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getPreviousQuantity() {
        return previousQuantity;
    }

    public void setPreviousQuantity(Double previousQuantity) {
        this.previousQuantity = previousQuantity;
    }

    public Product getParentProduct() {
        return parentProduct;
    }

    public void setParentProduct(Product parentProduct) {
        this.parentProduct = parentProduct;
    }

    private Long id;
    private ManufactOrder manufactOrder;
    private Product product;
    @JsonIgnore
    private MOProductDTO previousProduct;
    private ManufactOrder manufactFrom;
    @JsonIgnore
    private boolean manufactFromChange;
    private ManufactOrderProdStatus manufactOrderProdStatus;
    private ManufactOrderProdStatus manufactOrderPreviousProdStatus;
    private Double quantity;
    @JsonIgnore
    private Double previousQuantity;
    private Product parentProduct;

    public ManufactOrderProductDTO(ManufactOrderProduct manufactProd) {
        this.id = manufactProd.getId();
        this.manufactOrder = manufactProd.getManufactOrder();
        this.product = manufactProd.getProduct();
        this.previousProduct = manufactProd.getPreviousProduct();
        this.manufactFrom = manufactProd.getManufactFrom();
        this.manufactFromChange = manufactProd.isManufactFromChange();
        this.manufactOrderProdStatus = manufactProd.getManufactOrderProdStatus();
        this.manufactOrderPreviousProdStatus = manufactProd.getManufactOrderPreviousProdStatus();
        this.quantity = manufactProd.getQuantity();
        this.previousQuantity = manufactProd.getPreviousQuantity();
        this.parentProduct = manufactProd.getParentProduct();
    }
}
