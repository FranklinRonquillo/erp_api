package co.com.flexiespumas.erp.request.masterusers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdMasterUserRequest {

    private String name;

    private String email;
}
