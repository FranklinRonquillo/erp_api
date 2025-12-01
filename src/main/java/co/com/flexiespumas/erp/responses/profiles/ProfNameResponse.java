package co.com.flexiespumas.erp.responses.profiles;

import com.fasterxml.jackson.annotation.JsonInclude;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProfNameResponse {
    private Long id;
    private String fullName;
    private String firstName;
    private String middleName;
    private String lastName;
    private String maidenName;
    private String usernameCode;
    private String email;

    public ProfNameResponse(Profile profile) {
        this.id = profile.getId();
        this.fullName = profile.getFullName();
        this.firstName = profile.getFirstName();
        this.middleName = profile.getMiddleName();
        this.lastName = profile.getLastName();
        this.maidenName = profile.getMaidenName();
        this.usernameCode = (profile.getUser() != null ? profile.getUser().getUsernameCode() : null);
        this.email = (profile.getUser() != null ? profile.getUser().getEmail() : null);
    }
}
