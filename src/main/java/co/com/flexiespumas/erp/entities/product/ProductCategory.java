package co.com.flexiespumas.erp.entities.product;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product_categories")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ProductCategory {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Category.class)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Product.class)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
