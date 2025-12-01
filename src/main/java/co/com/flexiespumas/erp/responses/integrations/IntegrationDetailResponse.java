package co.com.flexiespumas.erp.responses.integrations;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.responses.parametrizedmodel.StructByTypeResponse;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IntegrationDetailResponse {

    private IntegrationResponse integration;

    private List<StructByTypeResponse> structByType;

    private List<ColumnTResponse> selectedColumns;

    public IntegrationDetailResponse(
            IntegrationResponse integration, 
            List<StructByTypeResponse> structByType, 
            List<ColumnTResponse> selectedColumns
        ) {

        this.integration = integration;
        this.structByType = structByType;
        this.selectedColumns = selectedColumns;
    }
}