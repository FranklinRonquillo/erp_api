package co.com.flexiespumas.erp.enums.events;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SourceEventEnum {

    SOURCE_ORGANIZATION("macropay.hr.organization"),
    SOURCE_USERS("macropay.hr.users"),
    SOURCE_INCIDENTS("macropay.hr.incidents"),
    SOURCE_EVENTS("macropay.hr.events"),
    SOURCE_DEBTORS("macropay.hr.debtors");

    private final String source;
}
