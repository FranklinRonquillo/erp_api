package co.com.flexiespumas.erp.projections.integrations;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProfilesListForRegisterInIntegration {

    private String platformKeyword;
    private List<ProfilesForRegisterInIntegrationProjection> profiles;

    @Override
    public String toString() {
        return "ProfilesListForRegisterInIntegration{" +
                "platformKeyword='" + platformKeyword + '\'' +
                ", profiles=" + (profiles != null ? profiles.toString() : "null") +
                '}';
    }
}