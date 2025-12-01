package co.com.flexiespumas.erp.request.masterusers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MasterUserRequest {
    private String name;
    private Set<String> emails;
}
