package co.com.flexiespumas.erp.request.masterusers;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdMasterUserStatusRequest {
    @NotNull(message = "The status cannot be null")
    private Long statusId;
    @NotNull(message = "The masterUserIds cannot be null")
    private Set<Long> masterUserIds;
}
