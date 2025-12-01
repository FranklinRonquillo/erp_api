package co.com.flexiespumas.erp.entities.profiles;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "profile_status",
        indexes = {
                @Index(name = "idx_profile_status_name", columnList = "name")
        })
@Data
public class ProfileStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}

