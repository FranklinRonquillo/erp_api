package co.com.flexiespumas.erp.objects.profiles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.objects.utils.FileDocument;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfEventObj {
    private Long masterProfileId;
    private Long userId;
    private ProfAuthObj authorizationObject;
    private Long masterProfileStatus;
    private String usernameCode;
    private LocalDate birthdate;
    private FileDocument imageFile;

    public ProfEventObj(Profile profile) {
        this.masterProfileId = profile.getId();
        this.userId = profile.getUser().getId();
        this.authorizationObject = (profile.getAuthorizationObject() != null ? new ProfAuthObj(profile) : null);
        this.masterProfileStatus = profile.getProfileStatus().getId();
        this.usernameCode = profile.getUser().getUsernameCode();
        this.birthdate = profile.getBirthdate();
        this.imageFile = profile.getImageFile();
    }
}
