package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderScheduleType;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderScheduleTypeRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ManufactOrderScheduleTypeService {

    @Autowired
    ManufactOrderScheduleTypeRepository manufactOrderScheduleTypeRepository;

    public List<ManufactOrderScheduleType> findAllManufactOrderScheduleTypes() {
        return manufactOrderScheduleTypeRepository.findAllByIsActiveTrue();
    }

    public ManufactOrderScheduleType findManufactOrderScheduleTypeById(Long scheduleTypeId) {
        Optional<ManufactOrderScheduleType> optional = manufactOrderScheduleTypeRepository.findByIdAndIsActiveTrue(scheduleTypeId);
        if (optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The manufacture order schedule type was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    @Transactional
    public ManufactOrderScheduleType createManufactOrderScheduleType(NameRequest nameRequest) {
        Optional<ManufactOrderScheduleType> optional = manufactOrderScheduleTypeRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOSTP01", "Request exception",
                    Collections.singletonList("The manufactureOrderScheduleType " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ManufactOrderScheduleType manufactOrderScheduleType = new ManufactOrderScheduleType();
        manufactOrderScheduleType.setName(nameRequest.getName());
        manufactOrderScheduleType.setActive(true);
        manufactOrderScheduleTypeRepository.save(manufactOrderScheduleType);
        return manufactOrderScheduleType;
    }

    @Transactional
    public ManufactOrderScheduleType updateManufactOrderScheduleType(NameRequest nameRequest, Long scheduleTypeId) {
        ManufactOrderScheduleType manufactOrderScheduleType = this.findManufactOrderScheduleTypeById(scheduleTypeId);
        if (!manufactOrderScheduleType.getName().equals(nameRequest.getName())){
            Optional<ManufactOrderScheduleType> optional = manufactOrderScheduleTypeRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
            if (!optional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MOSTP01", "Request exception",
                        Collections.singletonList("The manufactureOrderScheduleType " + nameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            manufactOrderScheduleType.setName(nameRequest.getName());
            manufactOrderScheduleTypeRepository.save(manufactOrderScheduleType);
        }
        return manufactOrderScheduleType;
    }

    public ManufactOrderScheduleType deleteManufactOrderScheduleType(Long scheduleTypeId) {
        if (this.verifyUsingManufactOrderScheduleType(scheduleTypeId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOSTP02", "Request exception",
                    Collections.singletonList("The manufacture Order Schedule Type cannot be deleted, it has assigned manufacture Order Schedules"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ManufactOrderScheduleType manufactOrderScheduleType = this.findManufactOrderScheduleTypeById(scheduleTypeId);
        manufactOrderScheduleType.setActive(false);
        manufactOrderScheduleTypeRepository.save(manufactOrderScheduleType);
        return manufactOrderScheduleType;
    }

    public boolean verifyUsingManufactOrderScheduleType(Long scheduleTypeId) {
        Optional<ManufactOrderScheduleType> manufactOrderScheduleType = manufactOrderScheduleTypeRepository.verifyUsingManufactOrderScheduleType(scheduleTypeId);
        return !manufactOrderScheduleType.isEmpty();
    }
}
