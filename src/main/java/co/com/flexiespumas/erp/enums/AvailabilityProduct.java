package co.com.flexiespumas.erp.enums;

public enum AvailabilityProduct {
    AVAILABLE, RESTRICTED_TO_ALTERNATIVES, RESTRICTED_TO_PRODUCTION, RESTRICTED, UNAVAILABLE;

    public String getParam() {
        switch (this) {
            case AVAILABLE:
                return "available";
            case RESTRICTED_TO_ALTERNATIVES:
                return "restricted_to_alternatives";
            case RESTRICTED_TO_PRODUCTION:
                return "restricted_to_production";
            case RESTRICTED:
                return "restricted";
            case UNAVAILABLE:
                return "unavailable";
            default:
                return null;

        }
    }

}
