package co.com.flexiespumas.erp.entities.masterusers;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "master_user_status",
        indexes = {
                @Index(name = "master_user_status_name_index", columnList = "name")
        })

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class MasterUserStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
