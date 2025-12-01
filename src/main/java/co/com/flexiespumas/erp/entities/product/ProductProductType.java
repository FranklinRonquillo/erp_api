package co.com.flexiespumas.erp.entities.product;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product_product_types")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ProductProductType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductType getProductType() {
        return productType;
    }

    public void setProductType(ProductType productType) {
        this.productType = productType;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ProductType.class)
    @JoinColumn(name = "product_type_id", nullable = false)
    private ProductType productType;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Product.class)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
