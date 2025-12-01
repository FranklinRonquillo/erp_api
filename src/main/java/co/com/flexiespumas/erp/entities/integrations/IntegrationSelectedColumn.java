package co.com.flexiespumas.erp.entities.integrations;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "integration_selected_columns",
        indexes = {
                @Index(name = "idx_integration_selected_columns_integration_id", columnList = "integration_id"),
                @Index(name = "idx_integration_selected_columns_column_id", columnList = "column_id")
        })
public class IntegrationSelectedColumn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "integration_id", nullable = false)
    private Integration integration;

    @ManyToOne()
    @JoinColumn(name = "column_id", nullable = false)
    private IntegrationEmailColumn column;
}