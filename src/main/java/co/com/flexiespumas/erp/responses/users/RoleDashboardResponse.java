package co.com.flexiespumas.erp.responses.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.flexiespumas.erp.projections.users.RoleDashboardProjection;
import co.com.flexiespumas.erp.responses.utils.DefaultNameResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleDashboardResponse {
    private Long id;
    private String roleName;
    private List<TagResponse> tags;
    private Integer usersCount;
    private LocalDate updatedAt;
    private DefaultNameResponse status;

    public RoleDashboardResponse(RoleDashboardProjection role, ObjectMapper objectMapper) {
        this.id = role.getId();
        this.roleName = role.getRoleName();
        this.updatedAt = role.getUpdatedAt();
        this.usersCount = role.getUsersCount();
        if (role.getStatusId() != null) {
            this.status = new DefaultNameResponse(role.getStatusId(), role.getStatusName());
        }
        try {
            this.tags = objectMapper.readValue(
                    role.getTagsJson(),
                    new TypeReference<>() {
                    });
        } catch (Exception e) {
            this.tags = List.of();
        }
    }
}