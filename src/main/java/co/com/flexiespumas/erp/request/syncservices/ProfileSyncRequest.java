package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.objects.utils.AuthorizationObject;
import co.com.flexiespumas.erp.objects.utils.FileDocument;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@EqualsAndHashCode(callSuper = true)
public class ProfileSyncRequest extends UpdProfileSyncRequest {

    @NotNull(message = "The userId cannot be null")
    private Long userId;

    @NotNull(message = "The masterProfileId cannot be null")
    private Long masterProfileId;

    @NotNull(message = "The authorizationObject cannot be null")
    private AuthorizationObject authorizationObject;

    @NotNull(message = "The masterProfileStatusId cannot be null")
    private Long masterProfileStatusId;

    @NotNull(message = "The usernameCode cannot be null")
    private String usernameCode;

    private Long approvalManagerProfileId;

    private Long humanCapitalManagerProfileId;

    private FileDocument imageFile;

    private int vacationDays;
}
