package co.com.flexiespumas.erp.request.profiles;

import lombok.Data;

import java.util.Set;

@Data
public class LogoutProfRequest {
    private Set<Long> profileIds;
}
