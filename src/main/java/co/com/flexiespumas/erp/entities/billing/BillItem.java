package co.com.flexiespumas.erp.entities.billing;

import co.com.flexiespumas.erp.entities.transaction.Bill;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "bill_item")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class BillItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "unit_price")
    private double unitPrice;

    @ManyToOne
    @JoinColumn(name = "bill_id")
    private Bill bill;

}
