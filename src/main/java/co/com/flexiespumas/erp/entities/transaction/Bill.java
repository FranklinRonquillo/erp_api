package co.com.flexiespumas.erp.entities.transaction;

import java.time.LocalDateTime;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.entities.billing.BillItem;
import co.com.flexiespumas.erp.entities.user.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "bills")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "code", unique = true, nullable = false)
    private String code;
    @Column(name = "description")
    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler", "createdBy" })
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users createdBy;

    @ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler", "updatedBy" })
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users updatedBy;

    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Client.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = BillStatus.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_status_id", nullable = false)
    private BillStatus billStatus;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = BillType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_type_id", nullable = false)
    private BillType billType;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = Transaction.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;

    @Column(name = "subtotal")
    private Double subtotal;
    @Column(name = "iva")
    private Double iva;
    @Column(name = "discount")
    private Double discount;
    @Column(name = "total")
    private Double total;

    @Column(name = "invoice_items")
    private String invoiceItems;

    @Column(name = "electronic_invoices")
    private String electronicInvoices;

    @Column(name = "software_config")
    private String softwareConfig;

    @OneToMany(mappedBy = "bill", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<BillItem> items;
}
