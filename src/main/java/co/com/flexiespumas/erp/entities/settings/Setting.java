package co.com.flexiespumas.erp.entities.settings;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "settings", indexes = {
                @Index(name = "idx_settings_country", columnList = "country"),
                @Index(name = "idx_settings_time_format", columnList = "time_format"),
                @Index(name = "idx_settings_uses_default_holidays", columnList = "uses_default_holidays"),
                @Index(name = "idx_settings_name", columnList = "name"),
                @Index(name = "idx_settings_accepted_terms", columnList = "accepted_terms"),
                @Index(name = "idx_settings_accepted_terms_date", columnList = "accepted_terms_date"),
                @Index(name = "idx_settings_license_from", columnList = "license_from"),
                @Index(name = "idx_settings_license_to", columnList = "license_to"),
                @Index(name = "idx_settings_license_type_name", columnList = "license_type_name")
})
@Data
public class Setting {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @OneToOne(targetEntity = SettingParameter.class)
        @JoinColumn(name = "country")
        private SettingParameter country;

        @OneToOne(targetEntity = SettingParameter.class)
        @JoinColumn(name = "time_format")
        private SettingParameter timeFormat;

        @Column(name = "uses_default_holidays")
        private Boolean usesDefaultHolidays;

        private String name;

        @Column(name = "accepted_terms")
        private Boolean acceptedTerms;

        @Column(name = "accepted_terms_date")
        private LocalDateTime acceptedTermsDate;

        @Column(name = "license_from")
        private LocalDateTime licenseFrom;

        @Column(name = "license_to")
        private LocalDateTime licenseTo;

        @Column(name = "license_type_name")
        private String licenseTypeName;
}
