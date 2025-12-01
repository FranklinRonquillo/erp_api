package co.com.flexiespumas.erp.responses.integrations;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class EntitiesWithColumnsResponse {

    List<ColumnTResponse> profile;
    List<ColumnTResponse> workPositionCategory;
    List<ColumnTResponse> costCenter;
    List<ColumnTResponse> workPosition;
    List<ColumnTResponse> store;
}