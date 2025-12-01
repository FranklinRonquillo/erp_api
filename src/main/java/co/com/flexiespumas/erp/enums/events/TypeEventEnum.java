package co.com.flexiespumas.erp.enums.events;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TypeEventEnum {
    /* ORGANIZATION EVENTS */
    CREATE_PROFILE("organization.createProfile"),
    UPDATE_PROFILE("organization.updateProfile"),
    UPDATE_PROFILE_STATUS("organization.updateProfileStatus"),
    UPDATE_PROFILE_IMAGE("organization.updateProfileImage"),
    UPDATE_AUTHORIZATION_PROFILE("organization.updateAuthorizationProfile"),
    UPDATE_MASSIVE_WORKPOSITION("organization.updateMassiveWorkPosition"),
    UPDATE_MASSIVE_STORE("organization.updateMassiveStores"),
    UPDATE_MASSIVE_COST_CENTER("organization.updateMassiveCostCenters"),
    UPDATE_MASSIVE_COMP_TAB("organization.updateMassiveCompensationTab"),
    UPDATE_MASSIVE_COMP_CATEGORY("organization.updateMassiveCompensationCategory"),
    UPDATE_MASSIVE_WORK_POS_CATEGORY("organization.updateMassiveWorkPositionCategory"),
    ACTIVATE_PROFILE("organization.activateProfile"),
    DEACTIVATE_PROFILE("organization.deactivateProfile"),
    ASSIGN_MASSIVE_GROUPS("organization.assignMassiveGroups"),
    UNASSIGN_MASSIVE_GROUPS("organization.unassignMassiveGroups"),
    ASSIGN_MASSIVE_APPROVAL_MANAGERS("organization.assignMassiveApprovalManager"),
    UPDATE_APPROVAL_MANAGER("organization.updateApprovalManager"),
    ASSIGN_MASSIVE_HUMAN_CAPITAL_MANAGER("organization.assignMassiveHumanCapitalManager"),
    UPDATE_HUMAN_CAPITAL_MANAGER("organization.updateHumanCapitalManager"),
    MIGRATE_PROFILES("organization.syncProfileMigration"),
    MIGRATE_MANAGERS("organization.syncManagerMigration"),
    ASSIGN_VENDOR_GROUP_CODES("organization.assignVendorGroup"),

    /* USERS EVENTS */
    USER_UPDATE_PROFILE_STATUS("users.updateStatusProfile"),
    USER_UPDATE_AUTH_PROFILE("users.updateAuthorizationProfile"),
    USER_UPDATE_EXTERNAL_ID("users.updateExternalId"),
    USERS_UPDATE_TOKEN_SESSION("users.sendToken"),
    UPDATE_AUTHORIZATION_OBJECT_PROFILE("users.updateAuthorizationProfile"),
    ;

    private final String typeEvent;

}
