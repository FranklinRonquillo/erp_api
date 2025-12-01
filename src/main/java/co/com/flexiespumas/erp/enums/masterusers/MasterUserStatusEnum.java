package co.com.flexiespumas.erp.enums.masterusers;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MasterUserStatusEnum {
    ACTIVE(1L, "active"),
    INACTIVE(2L, "inactive"),
    LOCKED(3L, "locked"),
    SUSPENDED(4L, "suspended"),
    DRAFT(5L, "draft"),;

    private final Long masterUserStatusId;
    private final String value;

}
