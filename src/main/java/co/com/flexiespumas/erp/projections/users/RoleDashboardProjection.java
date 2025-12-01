package co.com.flexiespumas.erp.projections.users;

import java.time.LocalDate;

public interface RoleDashboardProjection {
    Long getId();
    String getRoleName();
    LocalDate getUpdatedAt();
    Long getStatusId();
    String getStatusName();
    Integer getUsersCount();
    String getTagsJson();
}
