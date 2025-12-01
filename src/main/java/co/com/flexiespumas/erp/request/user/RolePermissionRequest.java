package co.com.flexiespumas.erp.request.user;

import java.util.Set;

public record RolePermissionRequest(Set<Long> permissionIds) {
}
