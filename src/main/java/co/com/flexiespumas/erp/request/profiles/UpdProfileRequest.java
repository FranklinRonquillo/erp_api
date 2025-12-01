package co.com.flexiespumas.erp.request.profiles;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import co.com.flexiespumas.erp.objects.utils.PhoneMask;
import co.com.flexiespumas.erp.request.utils.CostCenterRequest;
import co.com.flexiespumas.erp.request.utils.StoreRequest;
import co.com.flexiespumas.erp.request.utils.WorkPosCategoryRequest;
import co.com.flexiespumas.erp.request.utils.WorkPositionRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdProfileRequest {

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String email;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String firstName;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String middleName;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String lastName;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String maidenName;

    private String fullName;

    private PhoneMask phoneNumber;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthdate;

    private Boolean mobileAccess;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireddate;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String gender;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String civilStatus;

    private WorkPositionRequest workPosition;

    private WorkPosCategoryRequest workPositionCategory;

    private StoreRequest store;

    private CostCenterRequest costCenter;

    private Long approvalManagerProfileId;

    private Long roleId;

    private Long terminations;

    private Map<String, Object> fields;

    private String personalId;
}