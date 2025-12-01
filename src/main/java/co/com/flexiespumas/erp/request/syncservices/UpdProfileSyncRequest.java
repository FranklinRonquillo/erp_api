package co.com.flexiespumas.erp.request.syncservices;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import co.com.flexiespumas.erp.objects.utils.PhoneMask;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdProfileSyncRequest {
    private String firstName;
    private String middleName;
    private String lastName;
    private String maidenName;
    private String fullName;
    private LocalDate birthdate;
    private String gender;
    private PhoneMask phoneNumber;
    private LocalDate hiredDate;
    private WorkPosRequest workPosition;
    private StoreSyncRequest store;
    private String email;
    private boolean mobileAccess;
    private SimplyEntityRequest compTab;
    private SimplyEntityRequest compCategory;
    private SimplyEntityRequest costCenter;
    private SimplyEntityRequest workPositionCategory;
    private String geographyStructIds;
    private String geographyStructNames;
    private String organizativeStructIds;
    private String organizativeStructNames;
    private String mproKey;
    private Long terminations;
    private String enterId;
    private Long monthlySalary;
}
