package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PermTypeResponse {
    private Boolean read;
    private Boolean write;
    private Boolean download;
    private Boolean forward;
    private Boolean close;
    private Boolean process;
    private Boolean cancel;
}
