package co.com.flexiespumas.erp.objects.profiles;

import lombok.Data;

import java.util.List;

@Data
public class FilterProfile {
    private String search;
    private List<Long> statusId;

    public FilterProfile(String search, List<Long> statusId) {
        this.search = search;
        this.statusId = statusId;
    }
}
