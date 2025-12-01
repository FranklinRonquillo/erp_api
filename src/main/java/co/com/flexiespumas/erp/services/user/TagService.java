package co.com.flexiespumas.erp.services.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.flexiespumas.erp.entities.user.Tag;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.user.TagRepository;
import co.com.flexiespumas.erp.request.user.TagRequest;
import co.com.flexiespumas.erp.responses.users.TagResponse;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;

    public List<TagResponse> findAll(String name) {
        return tagRepository.findAll(name).stream()
                .map(TagResponse::new)
                .toList();
    }

    @Transactional
    public TagResponse save(TagRequest tagRequest) {
        this.existsByName(tagRequest.name());
        return new TagResponse(tagRepository.save(new Tag(tagRequest)));
    }

    @Transactional
    public TagResponse update(Long id, TagRequest tagRequest) {
        Tag tag = this.findById(id);
        boolean updated = false;
        if (!tagRequest.name().equals(tag.getName())) {
            this.existsByName(tagRequest.name());
            tag.setName(tagRequest.name());
            updated = true;
        }
        if (!tagRequest.color().equalsIgnoreCase(tag.getColor())) {
            tag.setColor(tagRequest.color().toUpperCase());
            updated = true;
        }
        if (updated) {
            tagRepository.save(tag);
        }
        return new TagResponse(tag);
    }

    @Transactional
    public TagResponse delete(Long id) {
        Tag tag = this.findById(id);
        tagRepository.deleteById(id);
        return new TagResponse(tag);
    }

    public Tag findById(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(ExceptionCodeEnum.C01TAG01));
    }

    private void existsByName(String name) {
        if (tagRepository.existsByNameIgnoreCase(name)) {
            throw new BadRequestException(ExceptionCodeEnum.C01TAG02);
        }
    }

    public List<Tag> findAllById(Set<Long> ids) {
        return tagRepository.findAllById(ids);
    }
}
