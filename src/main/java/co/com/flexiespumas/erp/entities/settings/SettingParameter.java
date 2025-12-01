package co.com.flexiespumas.erp.entities.settings;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "setting_parameters",
        indexes = {
                @Index(name = "idx_setting_parameters_name", columnList = "name"),
                @Index(name = "idx_setting_parameters_type", columnList = "type")
        })
@Data
public class SettingParameter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(length = 1500)
    private String value;

    private String type;
}
