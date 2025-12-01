package co.com.flexiespumas.erp.projections.integrations;

import java.util.Map;

import co.com.flexiespumas.erp.responses.objects.WorkPositionResponse;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProfilesForRegisterInIntegrationProjection {

    private String hrId;
    
    private String firstName;

    private String middleName;

    private String lastName;
    
    private String maidenName;

    private String gender;

    private String civilStatus;

    private String hiredDate;
    
    private String birthDate;

    private String email;
    
    private String phoneNumber;
    
    private String curp;

    private String rfc;

    private String calle;
    
    private String calle2;
    
    private String numero;

    private String numeroInt;
    
    private String colonia;

    private String zip_code;

    private Map<String, Object> residence;

    private String grupoVendedor;
    
    private String codeBanxico;
    
    private String accountHolder;

    private String accountNumber;

    // private String banckKey;
    
    private String clave;
    
    private String password;
    
    // private String countryCode = "CO";
    private String banckCountry = "CO";
    private String profile = "Vendedor";
    private String departamento = "Operaciones";

    private WorkPositionResponse workPosition;

    @Override
    public String toString() {
        return "ProfilesForRegisterInIntegrationProjection {" +
                "hrId='" + hrId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", middleName='" + middleName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", maidenName='" + maidenName + '\'' +
                ", gender='" + gender + '\'' +
                ", civilStatus='" + civilStatus + '\'' +
                ", hiredDate='" + hiredDate + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", curp='" + curp + '\'' +
                ", rfc='" + rfc + '\'' +
                ", calle='" + calle + '\'' +
                ", calle2='" + calle2 + '\'' +
                ", numero='" + numero + '\'' +
                ", numeroInt='" + numeroInt + '\'' +
                ", colonia='" + colonia + '\'' +
                ", zip_code='" + zip_code + '\'' +
                ", residence=" + (residence != null ? residence.toString() : "null") +
                ", grupoVendedor='" + grupoVendedor + '\'' +
                ", codeBanxico='" + codeBanxico + '\'' +
                ", accountHolder='" + accountHolder + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                //", bankKey='" + banckKey + '\'' +
                ", clave='" + clave + '\'' +
                ", password='" + password + '\'' +
                // ", countryCode='" + countryCode + '\'' +
                ", banckCountry='" + banckCountry + '\'' +
                ", profile='" + profile + '\'' +
                ", departamento='" + departamento + '\'' +
                ", workPosition=" + (workPosition != null ? workPosition.toString() : "null") +
                '}';
    }
}