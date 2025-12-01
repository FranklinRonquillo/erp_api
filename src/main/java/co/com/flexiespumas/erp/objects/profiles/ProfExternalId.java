package co.com.flexiespumas.erp.objects.profiles;

import lombok.*;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class ProfExternalId {

    Long masterProfileId;
    String platformKeyword;
    String externalId;
    String optionalExternalId;
}
