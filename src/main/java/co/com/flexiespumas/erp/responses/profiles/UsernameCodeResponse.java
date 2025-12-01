package co.com.flexiespumas.erp.responses.profiles;

import lombok.Data;

import java.util.List;
@Data
public class UsernameCodeResponse {
    private List<String> usernameCodes;

    public UsernameCodeResponse(List<String> usernameCodes) {
        this.usernameCodes = usernameCodes;
    }
}
