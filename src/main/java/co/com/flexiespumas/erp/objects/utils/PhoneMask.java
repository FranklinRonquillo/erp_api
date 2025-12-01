package co.com.flexiespumas.erp.objects.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PhoneMask {
    private String phoneNumber;
    private String mask;
    private String countryCode;
    private String dialCode;
}