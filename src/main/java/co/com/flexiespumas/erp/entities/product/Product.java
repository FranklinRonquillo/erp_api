package co.com.flexiespumas.erp.entities.product;

import co.com.flexiespumas.erp.objects.Meta;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Proxy;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
@Proxy(lazy = false)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String sku;
    @Column(name = "min_stock")
    private int minStock;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Brand.class)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = MeasureUnit.class)
    @JoinColumn(name = "measurement_unit_id", nullable = false)
    private MeasureUnit measureUnit;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ProductStatus.class)
    @JoinColumn(name = "product_status_id", nullable = false)
    private ProductStatus productStatus;
    private int quantity;
    @Column(name = "created_at")
    private LocalDateTime createAt;
    @Column(name = "updated_at")
    private LocalDateTime updateAt;
    @JdbcTypeCode(value = SqlTypes.JSON)
    private Meta meta;

}
