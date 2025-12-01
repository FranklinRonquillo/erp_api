package co.com.flexiespumas.erp.entities.billing;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "electronic_invoices")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ElectronicInvoices {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bill_id")
    private Integer billId;

    @Column(name = "xml_unsigned")
    private String xml_unsigned;
    @Column(name = "xml_signed")
    private String xml_signed;
    @Column(name = "cufe")
    private String cufe;
    @Column(name = "dian_document_id")
    private String dianDocumentId;
    @Column(name = "qr_code")
    private String qrCode;
    @Column(name = "status")
    private String status;
    @Column(name = "dian_response")
    private String dianResponse;
    @Column(name = "sent_at")
    private LocalDateTime sentAt;
    @Column(name = "signed_at")
    private LocalDateTime signedAt;
    @Column(name = "test_set_id")
    private Integer testSetId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
