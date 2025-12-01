package co.com.flexiespumas.erp.projections.integrations;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor

public class ProfileForEmailProjection {

    private Long id;
    private String firstName;

    List<String> nameColumns;
    List<String> valueColumns;
}