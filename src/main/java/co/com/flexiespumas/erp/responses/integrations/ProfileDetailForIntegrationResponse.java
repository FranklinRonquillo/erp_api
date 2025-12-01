package co.com.flexiespumas.erp.responses.integrations;

import java.time.LocalDate;

import co.com.flexiespumas.erp.entities.profiles.ProfileStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileDetailForIntegrationResponse {

    private String usernameCode;
    
    private Long id;

    private String firstName;

    private String middleName;

    private String lastName;

    private String maidenName;

    private String workPosition; //Se deja como workPosition para evitar realizar tantos cambios 
    
    private String store;
    
    private String costCenter;

    private LocalDate hiredDate;

    private ProfileStatus profileStatus;
}