package co.com.flexiespumas.erp.entities.transaction;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.product.Batche;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Long quantity;
    private Double amount;
    @JoinColumn(name = "created_at")
    private LocalDateTime createAt;
    @JoinColumn(name = "updated_at")
    private LocalDateTime updateAt;
    @JoinColumn(name = "evidence_url")
    private String evidenceUrl;
    @JoinColumn(name = "evidence_key")
    @JsonIgnore
    private String evidenceKey;

    @ManyToOne(cascade = CascadeType.MERGE, optional = false, targetEntity = Batche.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batche batche;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = TransactionStatus.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_status_id", nullable = false)
    private TransactionStatus transactionStatus;

    @ManyToOne(cascade = CascadeType.ALL, optional = false, targetEntity = TransactionType.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_type_id", nullable = false)
    private TransactionType transactionType;


    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Client.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne(cascade = CascadeType.ALL, targetEntity = Provider.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
    private Provider provider;

    @ManyToOne(cascade = CascadeType.ALL, targetEntity = PurchaseInvoice.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_invoice_id")
    private PurchaseInvoice purchaseInvoice;

    @ManyToOne(cascade = CascadeType.ALL, targetEntity = SellInvoice.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "sell_invoice_id")
    private SellInvoice sellInvoice;

    @ManyToOne(cascade = CascadeType.MERGE, targetEntity = ManufactOrder.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacture_order_id")
    private ManufactOrder manufactOrder;

}
