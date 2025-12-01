package co.com.flexiespumas.erp.request.profiles;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import co.com.flexiespumas.erp.configs.SpaceDeserializer;
import co.com.flexiespumas.erp.objects.utils.FileDocument;
import co.com.flexiespumas.erp.objects.utils.PhoneMask;
import co.com.flexiespumas.erp.request.utils.CostCenterRequest;
import co.com.flexiespumas.erp.request.utils.StoreRequest;
import co.com.flexiespumas.erp.request.utils.WorkPosCategoryRequest;
import co.com.flexiespumas.erp.request.utils.WorkPositionRequest;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileRequest {

    @NotNull(message = "The user email cannot be null")
    @Email(message = "Must be a valid email")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String email;

    @NotNull(message = "The status cannot be null")
    private Long statusId;

    private Long createBy;

    @NotNull(message = "The first name cannot be null")
    @NotEmpty(message = "The first name cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String firstName;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String middleName;

    @NotNull(message = "The last name cannot be null")
    @NotEmpty(message = "The last name cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String lastName;

    @JsonDeserialize(using = SpaceDeserializer.class)
    private String maidenName;

    private String fullName;

    @NotNull(message = "The password cannot be null")
    @NotEmpty(message = "The password cannot be empty")
    private String password;

    private PhoneMask phoneNumber;

    @NotNull(message = "The birthdate cannot be null")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthdate;

    private FileDocument imageFile;

    private boolean mobileAccess;

    @NotNull(message = "The hireddate cannot be null")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireddate;

    @NotNull(message = "The gender cannot be null")
    @NotEmpty(message = "The gender cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String gender;

    @NotNull(message = "The civilStatus cannot be null")
    @NotEmpty(message = "The civilStatus cannot be empty")
    @JsonDeserialize(using = SpaceDeserializer.class)
    private String civilStatus;

    @NotNull(message = "The workPosition cannot be null")
    private WorkPositionRequest workPosition;

    @NotNull(message = "The workPositionCategory cannot be null")
    private WorkPosCategoryRequest workPositionCategory;

    @NotNull(message = "The store cannot be null")
    private StoreRequest store;

    @NotNull(message = "The costCenter cannot be null")
    private CostCenterRequest costCenter;

    private Long approvalManagerProfileId;

    private Map<String, String> fields;
    
    @NotNull(message = "The personalIdType cannot be null")
    private Long personalIdType;
    @NotBlank(message = "The personalId cannot be empty or null")
    private String personalId;
}