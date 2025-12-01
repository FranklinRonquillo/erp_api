package co.com.flexiespumas.erp.entities.masterusers;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "master_user_types",
        indexes = {
                @Index(name = "master_user_types_name_index", columnList = "name"),
                @Index(name = "master_user_types_keyword_index", columnList = "keyword")
        })

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class MasterUserType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    @JoinColumn(name = "is_active")
    private boolean active;
    private String keyword;
}
