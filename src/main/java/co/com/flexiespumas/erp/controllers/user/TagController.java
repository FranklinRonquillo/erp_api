package co.com.flexiespumas.erp.controllers.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import co.com.flexiespumas.erp.annotations.ModuleVerify;
import co.com.flexiespumas.erp.enums.utils.ModulesEnum;
import co.com.flexiespumas.erp.request.user.TagRequest;
import co.com.flexiespumas.erp.responses.users.TagResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.user.TagService;

import java.util.List;

@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
@ModuleVerify(enumValue = ModulesEnum.TAGS)
public class TagController {

    private final TagService tagService;

    // ----------METODOS GET----------

    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<TagResponse>> findAll(@RequestParam(required = false) String name) {
        return new DefaultResponse<>(tagService.findAll(name));
    }

    // ----------METODOS POST----------
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DefaultResponse<TagResponse> save(@RequestBody @Valid TagRequest tagRequest) {
        return new DefaultResponse<>(tagService.save(tagRequest));
    }

    // ----------METODOS PUT----------

    @PutMapping("/{id}")
    public DefaultResponse<TagResponse> update(@PathVariable Long id,
            @RequestBody @Valid TagRequest tagRequest) {
        return new DefaultResponse<>(tagService.update(id, tagRequest));
    }

    // ----------METODOS DELETE----------

    @DeleteMapping("/{id}")
    public DefaultResponse<TagResponse> delete(@PathVariable Long id) {
        return new DefaultResponse<>(tagService.delete(id));
    }
}
