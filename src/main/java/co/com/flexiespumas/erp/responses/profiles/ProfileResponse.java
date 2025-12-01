package co.com.flexiespumas.erp.responses.profiles;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileStatus;
import co.com.flexiespumas.erp.objects.profiles.ProfAuthObj;
import co.com.flexiespumas.erp.objects.utils.FileDocument;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProfileResponse {
    private Long id;
    private String fullName;
    private String firstName;
    private String middleName;
    private String lastName;
    private String maidenName;
    private FileDocument imageFile;
    private LocalDate hiredDate;
    private ProfileStatus profileStatus;
    private Long userId;
    private String usernameCode;
    private String gender;
    private String email;
    private String userPhone;
    private ProfNameResponse approvalManagerProfile;
    private boolean mobileAccess;
    private ProfAuthObj authorizationObject;
    private Long roleId;
    private String roleName;

    public ProfileResponse(Profile profile) {
        this.id = profile.getId();
        this.fullName = profile.getFullName();
        this.firstName = profile.getFirstName();
        this.middleName = profile.getMiddleName();
        this.lastName = profile.getLastName();
        this.maidenName = profile.getMaidenName();
        this.imageFile = profile.getImageFile();
        this.profileStatus = profile.getProfileStatus();
        this.usernameCode = (profile.getUser() != null ? profile.getUser().getUsernameCode() : null);
        this.userId = (profile.getUser() != null ? profile.getUser().getId() : null);
    }

    public ProfileResponse(Profile profile, String gender, String email) {
        this.id = profile.getId();
        this.fullName = profile.getFullName();
        this.firstName = profile.getFirstName();
        this.middleName = profile.getMiddleName();
        this.lastName = profile.getLastName();
        this.maidenName = profile.getMaidenName();
        this.imageFile = profile.getImageFile();
        this.profileStatus = profile.getProfileStatus();
        this.usernameCode = (profile.getUser() != null ? profile.getUser().getUsernameCode() : null);
        this.userId = (profile.getUser() != null ? profile.getUser().getId() : null);
        this.gender = gender;
        this.email = email;
    }
}
