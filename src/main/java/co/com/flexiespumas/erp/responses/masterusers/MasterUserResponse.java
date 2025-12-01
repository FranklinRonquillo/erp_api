package co.com.flexiespumas.erp.responses.masterusers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.objects.profiles.ProfAuthObj;
import co.com.flexiespumas.erp.responses.utils.DefaultNameResponse;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MasterUserResponse {
    private Long id;
    private String email;
    private String name;
    private DefaultNameResponse masterUserStatus;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private String usernameCode;
    private ProfAuthObj authorizationObject;
    private DefaultNameResponse rol;
    private Long masterUserTypeId;

    public MasterUserResponse(MasterUser masterUser, Role role) {
        this.id = masterUser.getId();
        this.email = masterUser.getEmail();
        this.name = masterUser.getName();
        this.masterUserStatus = new DefaultNameResponse(masterUser.getUserStatus());
        this.createdAt = masterUser.getCreatedAt();
        this.updatedAt = masterUser.getUpdatedAt();
        this.usernameCode = masterUser.getUsernameCode();
        this.authorizationObject = new ProfAuthObj(masterUser);
        this.rol = role != null ? new DefaultNameResponse(role) : null;
        this.masterUserTypeId = masterUser.getMasterUserType() != null ? masterUser.getMasterUserType().getId() : null;
    }
}
