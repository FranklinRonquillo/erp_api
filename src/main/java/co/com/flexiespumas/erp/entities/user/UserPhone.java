package co.com.flexiespumas.erp.entities.user;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_phones",
        indexes = {
                @Index(name = "idx_user_phones_imei", columnList = "imei"),
                @Index(name = "idx_user_phones_serial_number", columnList = "serial_number"),
                @Index(name = "idx_user_phones_is_active", columnList = "is_active"),
                @Index(name = "idx_user_phones_active_date", columnList = "active_date"),
                @Index(name = "idx_user_phones_inactive_date", columnList = "inactive_date"),
                @Index(name = "idx_user_phones_user_id", columnList = "user_id")
        })

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@SQLDelete(sql = "UPDATE user_phones SET deleted_at = current_timestamp WHERE id = ?")
public class UserPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String imei;
    @Column(name = "serial_number")
    private String serialNumber;
    @Column(name = "is_active", columnDefinition = "boolean default true")
    private boolean isActive;
    @Column(name = "active_date")
    private LocalDateTime activeDate;
    @Column(name = "inactive_date")
    private LocalDateTime inactiveDate;
    @ManyToOne(optional = false, targetEntity = Users.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private Users user;
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    @JsonIgnore
    private LocalDateTime updatedAt;
    @Column(name = "deleted_at")
    @JsonIgnore
    private LocalDateTime deletedAt;

    // device information
    private String model;
    private String brand;
    @Column(name = "device_name")
    private String deviceName;
    @Column(name = "device_year")
    private Integer deviceYear;
    @Column(name = "device_type")
    private String deviceType;
    @Column(name = "os_name")
    private String osName;
    @Column(name = "os_version")
    private String osVersion;
}
