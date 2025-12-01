package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.responses.utils.DefaultNameResponse;
import lombok.*;

import java.util.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubmoduleResponse extends DefaultNameResponse {
    private List<DefaultNameResponse> permissions;
}
