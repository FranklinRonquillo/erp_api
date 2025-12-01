package co.com.flexiespumas.erp.entities.orderformula;

import co.com.flexiespumas.erp.entities.product.Product;
import co.com.flexiespumas.erp.objects.manufactorder.MOProductDTO;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Data
@Entity
@Table(name = "manufacture_order_products")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ManufactOrderProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ManufactOrder.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacture_order_id", nullable = false)
    private ManufactOrder manufactOrder;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Product.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    /* Atributo para verificar si hubo una actualizacion en el producto utilizado */
    @JdbcTypeCode(value = SqlTypes.JSON)
    @JsonBackReference
    @Column(name = "previous_product")
    private MOProductDTO previousProduct;
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = ManufactOrder.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "manufactured_from")
    private ManufactOrder manufactFrom;
    /* Atributo para verificar si hubo una actualizacion en orden de cadena */
    // @JdbcTypeCode(value = SqlTypes.JSON)
    // @JsonBackReference
    @Column(name = "manufactured_from_change")
    private boolean manufactFromChange;
    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = ManufactOrderProdStatus.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacture_order_product_status_id", nullable = false)
    private ManufactOrderProdStatus manufactOrderProdStatus;
    /*
     * Atributo para validar si hubo una actualizacion de manufact order prod status
     */
    @JdbcTypeCode(value = SqlTypes.JSON)
    @Column(name = "manufacture_order_previous_product_status")
    private ManufactOrderProdStatus manufactOrderPreviousProdStatus;
    /* Para validar si la cantidad de producto requerido cambio */
    @Column(name = "previous_quantity")
    private Double previousQuantity;
    private Double quantity;
    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Product.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_product_id")
    private Product parentProduct;
}
