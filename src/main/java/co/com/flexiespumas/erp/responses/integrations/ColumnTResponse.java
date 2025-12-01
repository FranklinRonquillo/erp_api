package co.com.flexiespumas.erp.responses.integrations;

import co.com.flexiespumas.erp.entities.integrations.IntegrationEmailColumn;
import co.com.flexiespumas.erp.projections.integrations.IntegEmailColumnProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ColumnTResponse {
    private Long id;
    private String name;
    private String label;
    private String header;

    public ColumnTResponse(IntegrationEmailColumn column) {
        this.id = column.getId();
        this.name = column.getName();
        this.label = column.getLabel();
        this.header = column.getHeader();
    }

    public ColumnTResponse(IntegEmailColumnProjection column) {
        this.id = column.getId();
        this.name = column.getName();
        this.label = column.getLabel();
        this.header = column.getHeader();
    }
}