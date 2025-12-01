package co.com.flexiespumas.erp.entities.billing;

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
public class SoftwareConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "software_id")
    private String softwareId;

    @Column(name = "software_pin")
    private String softwarePin;

    @Column(name = "mode")
    private String mode;

    @Column(name = "certificate_path")
    private String certificatePath;

    @Column(name = "certificate_password")
    private String certificatePassword;

    @Column(name = "url_dian")
    private String urlDian;

    @Column(name = "test_set_id")
    private String testSetId;

    @Column(name = "company_nit")
    private String companyNit;
}
