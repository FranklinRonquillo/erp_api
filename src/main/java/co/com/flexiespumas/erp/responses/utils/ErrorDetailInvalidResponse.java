package co.com.flexiespumas.erp.responses.utils;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class ErrorDetailInvalidResponse extends ErrorDetailResponse {
    private List<DefaultNameResponse> invalids;

    public ErrorDetailInvalidResponse(String code, String description, List<String> fields, List<DefaultNameResponse> invalids) {
        super(code, description, fields);
        this.invalids = invalids;
    }
}
