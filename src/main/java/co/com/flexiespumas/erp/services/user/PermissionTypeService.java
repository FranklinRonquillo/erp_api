package co.com.flexiespumas.erp.services.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.PermissionType;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.user.PermissionTypeRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PermissionTypeService {

    private final PermissionTypeRepository permissionTypeRepository;

    public PermissionType findPermissionTypeById(Long permissionTypeId) {
        return this.checkOptionalEmpty(permissionTypeRepository.findById(permissionTypeId));
    }

    public PermissionType findPermissionTypeByName(String permissionTypeName) {
        return this.checkOptionalEmpty(permissionTypeRepository.findByNameEqualsIgnoreCase(permissionTypeName));
    }

    @Transactional
    public PermissionType createPermissionType(NameRequest nameRequest) {
        Optional<PermissionType> optional = permissionTypeRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        this.checkOptionalNotEmpty(optional);
        PermissionType permissionType = new PermissionType();
        permissionType.setName(nameRequest.getName());
        permissionTypeRepository.save(permissionType);
        return permissionType;
    }

    public PermissionType checkOptionalEmpty(Optional<PermissionType> optional) {
        if (optional.isEmpty()) {
            throw new NotFoundException(ExceptionCodeEnum.N01GNRC01);
        }
        return optional.get();
    }

    public void checkOptionalNotEmpty(Optional<PermissionType> optional) {
        if (optional.isPresent()) {
            throw new BadRequestException(ExceptionCodeEnum.C01GNRC01);
        }
    }
}
