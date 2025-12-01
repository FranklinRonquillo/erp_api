package co.com.flexiespumas.erp.responses.integrations;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.profiles.ProfileStatus;
import co.com.flexiespumas.erp.objects.utils.FileDocument;
import co.com.flexiespumas.erp.responses.objects.WorkPositionResponse;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfilesRespNotiResponse {
    private Long id;
    private String fullName;
    private LocalDate hiredDate;
    private ProfileStatus profileStatus;
    private FileDocument imageFile;
    private String email;
    private String userPhone;
    private WorkPositionResponse workPosition;
    private String usernameCode;

    public ProfilesRespNotiResponse(Profile profile) {
        this.id = profile.getId();
        this.fullName = profile.getFullName();
        this.hiredDate = (profile.getHiredDate() != null ? profile.getHiredDate() : null);
        this.profileStatus = profile.getProfileStatus();
        this.imageFile = profile.getImageFile();
        this.email = profile.getUser().getEmail();
        this.userPhone = profile.getPhoneNumber() != null ? profile.getPhoneNumber().getMask() : null;
        WorkPositionResponse wp = new WorkPositionResponse();
        wp.setDenomination(profile.getWorkPositionDenomination());
        this.workPosition = wp;
        this.usernameCode = (profile.getUser() != null ? profile.getUser().getUsernameCode() : null);
    }
}