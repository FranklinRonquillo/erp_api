package co.com.flexiespumas.erp.entities.user;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "modules", indexes = {
                @Index(name = "idx_modules_name", columnList = "name"),
                @Index(name = "idx_modules_parent_id", columnList = "parent_id")
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Module {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String label;
        @Column(name = "is_active")
        private boolean isActive;
        @Column(name = "is_visible", columnDefinition = "boolean default false")
        private boolean isVisible;
        private Integer position;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "parent_id")
        private Module parent;
}