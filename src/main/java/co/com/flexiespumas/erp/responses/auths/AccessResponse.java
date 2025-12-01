package co.com.flexiespumas.erp.responses.auths;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccessResponse {
    private boolean accessGranted;
}
