package co.com.flexiespumas.erp.responses.integrations;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileForIntegrationsResponse {

    private Long id;

    private String fullName;

    private String notificationsEmail;

    private String phoneNumber;

    public ProfileForIntegrationsResponse(Profile profile) {
        this.id = profile.getId();
        this.fullName = profile.getFullName();

        if(profile.getUser() != null) {
            this.notificationsEmail = profile.getUser().getEmail();
        }

        this.phoneNumber = profile.getPhoneNumber() != null ? profile.getPhoneNumber().getMask() : null;
    }
}