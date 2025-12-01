package co.com.flexiespumas.erp.responses.users;

import co.com.flexiespumas.erp.entities.user.PersonalIdType;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.entities.user.UserStatus;
import co.com.flexiespumas.erp.entities.user.Users;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    private String personalId;

    private UserStatus userStatus;

    private PersonalIdType personalIdType;

    private Role role;

    private LocalDate createdAt;

    private LocalDate updatedAt;

    private Long createdById;

    private Long updatedById;

    public UserResponse(Users user) {
        this.id = user.getId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.personalId = user.getPersonalId();
        this.userStatus = user.getUserStatus();
        this.personalIdType = user.getPersonalIdType();
        this.createdAt = user.getCreatedAt();
        this.updatedAt = user.getUpdatedAt();
        if (user.getCreatedBy() != null) {
            this.createdById = user.getCreatedBy().getId();
        }
        if (user.getUpdatedBy() != null) {
            this.updatedById = user.getUpdatedBy().getId();
        }
    }
}
