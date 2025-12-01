package co.com.flexiespumas.erp.enums.exceptions;

import lombok.Getter;

@Getter
public enum ExceptionCodeEnum {

    //    Codes From Mobile Service
    USR10("User manager is not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    USR11("User staff is not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    PAR01("Parameter is not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // Codes for integration
    S01GNRC01("Does not have permission for the organizations module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC02("Does not have permission for the users module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC03("Does not have permission for the events module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC04("Does not have permission for the incidents module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC05("Does not have permission for the debtors module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC06("Does not have permission for the payrolls module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC07("Does not have permission for the vcp module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC08("Does not have permission for the bonuses module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC09("The token is null", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC10("Invalid user", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC11("No session active, log in again", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC12("The token is not the token of the active session", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC13("Does not contain the module permissions", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC14("The token's Signature resulted invalid when verified", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC15("The token has expired", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC16("The token is invalid", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC17("Action allowed only for super admin", ExceptionEnum.SECURITY_EXCEPTION.getValue()),
    S01GNRC18("Does not have permission for the cxc module", ExceptionEnum.SECURITY_EXCEPTION.getValue()),


    //    NotFound Exception
    N01GNR01("The Id was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    N01GNR02("The Name was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    N01GNR03("The Code was not found(batchCode o sku code)", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    N01GNR04("The Email was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),

    //
    N01GNRC01("The object was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    N01GNRC02("An error occurred while communicating with the checker service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC03("An error occurred while communicating with the core event service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC04("An error occurred while communicating with the core organization service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC05("An error occurred while communicating with the core user service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC06("An error occurred while communicating with the core incidents service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC07("An error occurred while communicating with the core debtors service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC08("An error occurred while communicating with the core payroll service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC09("An error occurred while communicating with the core vcp service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    N01GNRC10("An error occurred while communicating with the core bonuses service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),

    //    AWS Cognito Service
    N01AWSS01("An error ocurred while communicating with cognito service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),
    //    AWS EventBridge Service
    N01AWSS02("An error ocurred while communicating with event bridge service", ExceptionEnum.INTERNAL_EXCEPTION.getValue()),

    //    Error Generico
    C01GNRC01("The object already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

//BadRequestException

    //    Users
    C01USER01("The user was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER02("The user is inactive", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER03("The user is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER04("The user is suspended", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER05("The password has been updated", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER06("Verify that the password matches", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER07("The user cannot be activated, is in an invalid status", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER08("The user is already activated", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER09("The user cannot be activated, he has not completed his profile", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER10("The user cannot be activated, does not have an assigned work period", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER11("The user already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER12("The profile status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER13("The user is already deactivated", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER14("The user has not completed his profile yet", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER15("The user cannot be activated, does not have an assigned an approval manager", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER16("It is not possible to register in the application without activating the user", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER17("The approver profile is invalid or not active", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER18("The work position of the approver does not correspond to the work position configured for the profile", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER19("The profile has not yet been assigned a work position", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER20("Cannot update the approval manager, the work position assigned to the profile does not have a work position set as approval manager", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER21("The user cannot be activated, does not have an assigned work position", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER22("The user is already suspended", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER23("The approval manager was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01USER24("The profile cannot be deactivated, it has assigned staff", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER25("Invalid dates, the start date cannot be greater than the end date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER26("Invalid dates, end date cannot be less than current date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER27("Invalid dates, the termination date cannot be less than the hired date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER28("Invalid dates, the last day worked cannot be less than the hired date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER29("Invalid dates, the imss termination date cannot be greater than the hired date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER30("Invalid dates, a request already exists in the requested date block", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER31("Invalid dates, the termination date cannot be less than the current date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER32("There is already a programmed deactivation for this profile", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USER33("The user email already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    User Phone
    C01USRP01("The imei was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP02("The imei is inactive", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP03("No more access codes can be requested, please contact an administrator", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP04("There are no active requests for password change", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP05("Invalid access code, please verify", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP06("The user has been blocked because he exceeded the maximum number of attempts", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP07("The access code is expired, please request a new one", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP08("The imei is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP09("The imei is already assigned to another user", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP10("The imei is not yet available for reassignment", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP11("Users are not allowed to register imei more than 3 times", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01USRP12("The imei is inactive, another device is already in use", ExceptionEnum.REQUEST_EXCEPTION.getValue()),


    //    Catalogues
    C01CARS01("The catalogue name already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS02("This (update) action cannot be performed because the catalog is related to other elements", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS03("This (delete) action cannot be performed because the catalog is related to other elements", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS04("This (update status) action cannot be performed because the catalog is related to other elements", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS05("This (update) action cannot be performed because the catalog is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS06("This (delete) action cannot be performed because the catalog is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS07("This (update status) action cannot be performed because the catalog is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS08("This (update) action cannot be performed because the catalog is related to solicitation catalog", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS09("This (delete) action cannot be performed because the catalog is related to solicitation catalog", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CARS10("This (update status) action cannot be performed because the catalog is related to solicitation catalog", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // Catalogue Options
    C01CAOP01("The catalogue option was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Solicitation Catalog
    C01SLCT01("The column was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    WorkPeriod
    C01WRKP01("Must add at least one work turn", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP02("The WorkPeriod cannot be deleted, it has assigned profiles", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP03("Se debe agregar al menos un perfil", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP04("Fechas inválidas, la fecha de inicio no puede ser mayor a la fecha de fin", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP05("Fechas inválidas, la fecha de inicio no puede ser menor o igual a la fecha actual", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP06("The WorkPeriod cannot be deactivated, it has assigned users", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP07("The maxDailyDuration is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP08("The WorkPeriod was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRKP09("The WorkPeriod already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    WorkTurn
    C01WRTR01("From and to is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRTR02("DurationId is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRTR03("The work period exceeds the maximum allowed number of hours in a week", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WRTR04("The work period exceeds the maximum allowed number of hours per day", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Role
    C01ROLE01("The role cannot be deleted because is a superadmin role", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ROLE02("The role cannot be deleted, it has assigned users", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ROLE03("The role already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ROLE04("The role is in invalid status", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ROLE05("The role is active status, cannot be edited audiences", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ROLE06("The role was not found.", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Module
    C01MODU01("The module is not a parent module", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Permission
    C01PERM01("Permission type invalid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PERM02("The permissions list cannot be empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Group
    C01GRPS01("El grupo no puede ser eliminado, este tiene perfiles asignados", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GRPS02("The Group cannot be deleted, it has assigned profiles", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GRPS03("Se debe agregar al menos un perfil", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GRPS04("Fechas inválidas, la fecha de inicio no puede ser mayor a la fecha de fin", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GRPS05("Fechas inválidas, la fecha de inicio no puede ser menor a la fecha actual", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    SenderService
    C01SNDR01("Message could not be sent to the mobile phone", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SNDR02("Unable to obtain contact information, please contact the administrator", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SNDR03("Message could not be sent to email", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Setting Parameter
    C01STTP01("Json conversion error", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Setting
    C01STNG01("The column was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    OrgEntity
    C01ORGE01("Must add at least one field", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE02("The organization entity cannot be deleted, it has assigned details", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE03("The id entity is duplicated in the list", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE04("The org entity parent is not org entity type child", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE05("The organization entity cannot be assigned has details assigned", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE06("The organization entity type is complete", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE07("There is more than one parent for the type of org entity type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE08("The organization entity cannot be deleted, it has assigned fields", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE09("It is not possible to delete the entity as it is linked to other entities", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGE10("The OrgEntity was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01ORGE11("The OrgEntity already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    OrgField
    C01OFLD01("It is not valid to update field type, check", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD02("The catalogueId cannot be empty for catalogue type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD03("The field min_chars is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD04("The field max_chars is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD05("The field min_value is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD06("The field max_value is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD07("The field required is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD08("The field unique is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD09("The fields min_chars and max_chars is required for text type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD10("The fields min_value and max_value is required for numeric type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD11("The fields min_currency and max_currency is required for currency type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD12(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD13("The value exceeds the maximum possible position", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD14("The field was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD15("The field already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD16("The field max_size is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD17("The field file_type is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD18("The fields max_size and file_type is required for file type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD19("The field max_range is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD20("The field max_date is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD21("The field min_time is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD22("The field max_time is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD23("The fields max_range and max_date is required for file type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD24("The fields min_time and max_time is required for file type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD25(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD26(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD27(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD28(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD29(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD30(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD31("The field min_currency is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD32("The field max_currency is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD33(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD34(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD35("A geographic structure has not been defined yet", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD36("The depth is required for the geographic field type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD37(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD38("The field is already in use, cannot be edited", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD39(ValidMessageEnum.FIELD_GEOG_CANNOT_EDITED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD40("The field subdirectories is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD41("The fields subdirectories and file_type is required for directory type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD42("The field is not a valid date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01OFLD43("The field is not a valid binary", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    OrgEntity Detail
    C01ORGD01("The organization entity detail cannot be updated, it has already already associated records", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD02(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD03(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD04(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD05(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD06(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD07(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD08(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD09("The organization entity detail cannot be deleted, he has already already associated records", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD10("The organization entity detail cannot be deleted, is related as a parent", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD11("The organization entity detail was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD12("The organization entity detail already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGD13("The organization entity detail is not a parent or isn't related to this parent", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    OrgEntity Type
    C01ORET01("The configuration has not been completed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    OrgEntity Relationship
    C01ORGR01("The OrgEntity Relationship was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR02("The OrgEntity Relationship already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR03("The OrgEntity Relationshiplist cannot be empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR04("Could not create the relationship, a related cost center model already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR05("Could not create the relationship, a related comp tab model already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR06("Could not create the relationship, a related store model already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR07("Could not create the relationship, a related comp category model already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR08("Could not create the relationship, a related work position model already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR09("Could not create the relationship, a related work position category model already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01ORGR10("No model name was found to match", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Model Name
    C01MDLN01("The model name is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDLN02("The model name was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDLN03("The model name already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Model Field
    C01MDFD01("The model field is already in use, cannot be edited", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD02("The model field is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD03("It is not valid to update model field type, check", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD04("The catalogueId cannot be empty for catalogue type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD05(ValidMessageEnum.MAX_POSIBLE_POSITION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD06("The model field was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD07("The model field already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD08("The (delete) action cannot be performed because the model field is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD09("The (update) action cannot be performed because the model field is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MDFD10(ValidMessageEnum.MAX_POSIBLE_POSITION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Profile Section Field
    C01PSFD01("The profile section field was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PSFD02("The profile section field is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PSFD03("The (delete) action cannot be performed because the profile section field is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PSFD04("The profile section field already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PSFD05("The catalogueId cannot be empty for catalogue type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PSFD06(ValidMessageEnum.MAX_POSIBLE_POSITION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Cost Center
    C01CSTC01("The ModelField list cannot be empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC02("The cost center is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC03("Must add at least one cost center detail", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC04(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC05(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC06(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC07(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC08(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC09(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC10(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC11("No model fields related", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC12(ValidMessageEnum.CANNOT_DEACTIVE_IN_USE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC13("cost center was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC14("cost center already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC15(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC16(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC17("The cost center detail already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC18("The cost center detail was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC19(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC20(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC21(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC22(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC23(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC24(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC25(ValidMessageEnum.CODE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CSTC26(ValidMessageEnum.DENOMINATION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT27(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Cost Center Status
    C01CSTS01("The cost center status cannot be deleted, it has assigned cost centers", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Compensation Category
    C01CCAT01("The Compensation Category was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT02("The Compensation Category already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT03("The Compensation Category is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT04(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT05(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT06(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT07(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT08(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT09(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT10(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT11(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT12(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT13(ValidMessageEnum.CANNOT_DEACTIVE_IN_USE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT14(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT15(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT16(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT17(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT18(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT19(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT20(ValidMessageEnum.CODE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT21(ValidMessageEnum.DENOMINATION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCAT22(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Compensation Category Status
    C01CCST01("The Compensation Category Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCST02("The Compensation Category Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CCST03("The Compensation Category Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Compensation Tab
    C01CTAB01("The Compensation Tab was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB02("The Compensation Tab already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB03("The Compensation Tab is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB04(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB05(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB06(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB07(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB08(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB09(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB10(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB11("Must add at least one compensation tab detail", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB12(ValidMessageEnum.CANNOT_DEACTIVE_IN_USE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB13(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB14(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB15(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB16(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB17(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB18(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB19(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB20(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB21(ValidMessageEnum.CODE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB22(ValidMessageEnum.DENOMINATION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTAB23(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Compensation Tab Status
    C01CTST01("The Compensation Tab Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTST02("The Compensation Tab Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CTST03("The Compensation Tab Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Store
    C01STRE01("The Store was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE02("The Store already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE03("Must add at least one Store detail", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE04(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE05(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE06(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE07(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE08(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE09(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE10(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE11(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE12(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE13(ValidMessageEnum.CANNOT_DEACTIVE_IN_USE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE14("The Store is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE15("The Store detail already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE16("The Store detail was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE17(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE18(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE19(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE20(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE21("The Store Work Period was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE22("The Store Work Period already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE23(ValidMessageEnum.GEOGRAPHIC_STRUCT_DEFINED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE24(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE25(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE26(ValidMessageEnum.CODE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE27(ValidMessageEnum.DENOMINATION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STRE28(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Store Status
    C01STST01("The Compensation Tab Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STST02("The Compensation Tab Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01STST03("The Compensation Tab Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Work Position Category
    C01WPCA01("The Work Position Category was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA02("The Work Position Category already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA03("The Work Position Category is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA04("Must add at least one Work Position Category detail", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA05(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA06(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA07(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA08(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA09(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA10(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA11(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA12(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA13(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA14(ValidMessageEnum.CANNOT_DEACTIVE_IN_USE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA15(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA16(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA17(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA18(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA19(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA20(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA21(ValidMessageEnum.CODE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA22(ValidMessageEnum.DENOMINATION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCA23(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Contract
    C01CONT01("The Contract was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01CONT02("The Contract already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Work Position Category Status
    C01WPCS01("The Work Position Category Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCS02("The Work Position Category Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPCS03("The Work Position Category Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Work Position
    C01WPOS01("The Work Position was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS02("The Work Position already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS03("The Work Position is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS04("Must add at least one Work Position detail", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS05(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS06(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS07(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS08(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS09(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS10(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS11(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS12(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS13(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS14(ValidMessageEnum.CANNOT_DEACTIVE_IN_USE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS15(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS16(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS17(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS18(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS19("The work position detail already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS20("The work position detail was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS21("The organizative structure is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS22("The working position cannot be activated because it is incomplete", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS23(ValidMessageEnum.GEOGRAPHIC_STRUCT_DEFINED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS24(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS25(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS26(ValidMessageEnum.CODE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS27(ValidMessageEnum.DENOMINATION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPOS28(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Work Position Status
    C01WPST01("The Work Position Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPST02("The Work Position Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01WPST03("The Work Position Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // Profile Sections,
    C01PRSE01("The profile sections already exist ", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSE02("The profile sections was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSE03(ValidMessageEnum.MAX_POSIBLE_POSITION.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSE04("The total weight of profile sections exceeds 100%", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSE05("The total weight of profile sections must be 100%", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSE06("It cannot be deactivated because it already has multiple records", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //profile section value
    C01PRSV01("The profile section value was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV02("The profile section value already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV03(ValidMessageEnum.FIELD_NOT_UNIQUE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV04(ValidMessageEnum.FIELD_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV05(ValidMessageEnum.FIELD_MIN_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV06(ValidMessageEnum.FIELD_MAX_CHAR_REQUIRED.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV07(ValidMessageEnum.FIELD_MIN_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV08(ValidMessageEnum.FIELD_MAX_NUMBER.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV09(ValidMessageEnum.FIELD_MAX_SIZE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV10(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV11(ValidMessageEnum.FIELD_MAX_RANGE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV12(ValidMessageEnum.FIELD_MAX_DATE.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV13(ValidMessageEnum.FIELD_MIN_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV14(ValidMessageEnum.FIELD_MAX_HOUR.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV15(ValidMessageEnum.FIELD_MIN_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV16(ValidMessageEnum.FIELD_MAX_CURRENCY.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV17(ValidMessageEnum.FIELD_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRSV18(ValidMessageEnum.GEOGRAPHIC_STRUCT_INVALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Event Type
    C01EVTP01("The Event Type was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVTP02("The Event Type already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVTP03("The Event Type is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Event Date
    C01EVDT01("The Event Date was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT02("The Event Date already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT03("The Event Date is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT04("The event can only be edited by the owner", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT05("The event has been finalized", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT06("It is not possible to assign profiles because the event is global", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT07("The list of periods to be assigned to the event cannot be empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT08("The start date of the event cannot be longer than the end date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT09("The start time of the event cannot be longer than the end time", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT10("The document list cannot be empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT11("The description in the file is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT12("The type in the file is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT13("The field file is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT14("The field name or description is required for even data", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT15("The event data cannot be empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT16("The field is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT17("Invalid dates, start date cannot be less to current date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EVDT18("Cannot repeat time blocks for the same event", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Event Detail
    C01EDET01("The Event Detail was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Event Detail
    C01EDTP01("The Event Detail Type was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EDTP02("The Event Detail Type already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EDTP03("The Event Detail Type is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Solicitation Profile
    C01SOLP01("The Solicitation was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP02("The Solicitation already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP03("The Solicitation is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP04("A solicitation already exist in this period", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP05("The profile has no active vacations", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP06("The number of vacation days requested is greater than the number of vacation days remaining", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP07("Invalid dates, the start date cannot be greater than the end date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP08("Invalid dates, the start date cannot be less than the hired date", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SOLP09("The solicitation cannot be updated, his status is closed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Solicitation Status
    C01SLST01("The Solicitation Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SLST02("The Solicitation Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SLST03("The Solicitation Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Solicitation Types
    C01SLTP01("The Solicitation type was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SLTP02("The Solicitation type already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01SLTP03("The Solicitation type is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Profile Vacation
    C01PVAC01("The Profile Vacation was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PVAC02("The Profile Vacation already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PVAC03("The Profile Vacation is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PVAC04("The profile vacation cannot be updated, his status is closed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PVAC05("The remaining days is left than the requested days", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Vacations
    C01VACA01("The Vacation was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01VACA02("The Vacation already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01VACA03("The Vacation is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Profile Vacation Status
    C01PVST01("The Profile Vacation Status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PVST02("The Profile Vacation Status already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PVST03("The Profile Vacation Status is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Profile Directory
    C01PFDT01("The Profile Directory was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFDT02("The Profile Directory already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFDT03("The Profile Directory is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFDT04("The Profile Directory cannot be updated because is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFDT05("The Profile Directory cannot be deleted because is locked", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFDT06("The Profile Directory cannot be deleted, it has assigned files", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Profile File
    C01PFFL01("The Profile File was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFFL02("The Profile File already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PFFL03("The Profile File is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Employee Termination
    C01EMPT01("The Employee Termination was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT02("The Employee Termination already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT03("The Employee Termination is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT04("The field is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT05("The field is not unique", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT06("The field is less than the minimum number of characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT07("The field is greater than the maximum number of characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT08("The field is less than the minimum number", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT09("The field is greater than the maximum number", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT10("The file size is larger than the maximum file size allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT11("The file type is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT12("The field is greater than the maximum date range", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT13("The field is greater than the maximum date allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT14("The field is less than the minimum hour allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT15("The field is greater than the maximum hour allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT16("The field is less than the minimum currency", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT17("The field is greater than the maximum currency", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT18("The geographic structure does not comply with the predefined structure", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPT19("The field is invalid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Employee Suspension
    C01EMPS01("The Employee Termination was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS02("The Employee Termination already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS03("The Employee Termination is already in use, cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS04("The field is required", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS05("The field is not unique", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS06("The field is less than the minimum number of characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS07("The field is greater than the maximum number of characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS08("The field is less than the minimum number", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS09("The field is greater than the maximum number", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS10("The file size is larger than the maximum file size allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS11("The file type is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS12("The field is greater than the maximum date range", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS13("The field is greater than the maximum date allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS14("The field is less than the minimum hour allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS15("The field is greater than the maximum hour allowed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS16("The field is less than the minimum currency", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS17("The field is greater than the maximum currency", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS18("The geographic structure does not comply with the predefined structure", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01EMPS19("The field is invalid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // Integrations
    C01PLATT01("The Integration was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PLATT02("The RegisterTypeId is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT03("The IsExternal is required field when the registerType is MANUAL",
            ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT04("The ResponsibleId is required when registerType is MANUAL", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT05("The ExternalNames is required when isExternal is true", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT06("The ExternalSurnames is required when isExternal is true", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT07("The ExternalPhone is required when isExternal is true", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT08("The ExternalEmail is required when isExternal is true", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT09("The username is required when registerType is AUTOMATIC", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT10("The Endpoint is required when registerType is AUTOMATIC", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT11("The RegisterType was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PLATT12("The ResponsibleProfile was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PLATT13("The name already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT14("The NotificationsProfile was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PLATT15("The NotificationsProfileId is required when registerType is MANUAL isExternal is false",
            ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT16("The ExternalEmail is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT17("The secretKey must be between 10 and 255 characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT18("The endpoint must be less than 255 characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT19("The endpoint is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT20("The platform detail already exist", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT21("The Endpoint was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT22("The responsible's email is null", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT23("The platform was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT24("The platform can not be null", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT25("The Integration can not be updated, there are associated profiles", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT26("The registerType cannot be changed", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT27("The password is required when registerType is AUTOMATIC", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT28("The endpoint log in is required when registerType is AUTOMATIC", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT29("The endpoint log in is not valid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT30("The username must be less than 255 characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT31("The password must be less than 255 characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT32("The endpoint log in must be less than 255 characters", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT33("Password encryption error", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PLATT34("Password decryption error", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // Integrations Profiles
    C01PRPLAT01("The externalId cannot be null", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRPLAT02("The profile is already associated with the integration", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRPLAT03("The profile associated with the integration cannot be found",
            ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PRPLAT04("The status was not valid", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PRPLAT05("The externalId is already registered on the platform", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRPLAT06("The file could not be created", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRPLAT07("The integrationProfileId was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),
    C01PRPLAT08("The integrationProfileId cannot be deleted", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRPLAT09("The optionalExternalId is already registered on the platform", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01PRPLAT10("Error obtaining token", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // ProfileColumnsForEmail
    C01PROCOL01("The Profile Column was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),

    //    Master Users
    C01MUSR01("The master user is already associated to that type", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MUSR02("The email is already associated to a master user", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MUSR03("The master user was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01MUSR04("The master user is in draft status", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Master User Types
    C01MAUT01("The master user type was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Master User Status
    C01MAUS01("The master user status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Master User Access Status
    C01MAUA01("The master user access was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    Role Status
    C01ROLES01("The role status was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    //    TAGS
    C01TAG01("The tag was not found", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01TAG02("The tag already exists", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    // audiences
    C01AUD01("The audience is empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01AUD02("The audience configuration audience is invalid", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01AUD03("The audience was not found", ExceptionEnum.NOT_FOUND_EXCEPTION.getValue()),

    //    Generated File
    C01GEFI01("An error occurred while generating the excel file", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GEFI02("An error occurred while generating the pdf file", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GEFI03("An error occurred while generating the xml file", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GEFI04(ValidMessageEnum.FIELD_TYPE_VALID.getMessage(), ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GEFI05("An error occurred while consulting the information", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GEFI06("The file sent is empty", ExceptionEnum.REQUEST_EXCEPTION.getValue()),
    C01GEFI07("An error occurred while processing the file", ExceptionEnum.REQUEST_EXCEPTION.getValue()),

    ;

    private final String code;

    private final String message;
    private final String description;

    ExceptionCodeEnum(String message, String description) {
        this.code = this.name();
        this.message = message;
        this.description = description;
    }

    public static String getMessageFromCode(String code) {
        for (ExceptionCodeEnum exc : values()) {
            if (exc.getCode().equalsIgnoreCase(code)) {
                return exc.getMessage();
            }
        }
        return "";
    }
}