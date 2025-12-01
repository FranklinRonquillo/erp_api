package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderSchedule;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderScheduleType;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderScheduleRepository;
import co.com.flexiespumas.erp.request.manufactorder.ManufactOrderScheduleRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
public class ManufactOrderScheduleService {

    @Autowired
    ManufactOrderScheduleRepository manufactOrderScheduleRepository;

    @Autowired
    ManufactOrderScheduleTypeService manufactOrderScheduleTypeService;

    // find all manufacture order schedules in the database
    public List<ManufactOrderSchedule> findAllManufactOrderSchedules() {
        return manufactOrderScheduleRepository.findAll();
    }

    // find a ProductStatus in the database
    public ManufactOrderSchedule findManufactOrderScheduleById(Long manufactOrderScheduleId) {
        return manufactOrderScheduleRepository.findById(manufactOrderScheduleId)
                .orElseThrow(() -> new NotFoundException(
                        new ErrorResponse(new ErrorDetailResponse("N01GNR01", "NotFound exception",
                                Collections.singletonList("The manufact order schedule was not found")))));
    }

    // create a ProductStatus in the database
    public ManufactOrderSchedule createManufactOrderScheduleService(ManufactOrderScheduleRequest manufactOrderScheduleRequest) {
        if (manufactOrderScheduleRequest.getStartDate() == null || manufactOrderScheduleRequest.getEndDate() == null) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOSS01", "Request exception",
                    Collections.singletonList("The startDate and endDate cannot be null"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        if (manufactOrderScheduleRequest.getScheduleTypeId() == null) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOSS02", "Request exception",
                    Collections.singletonList("The scheduleTypeId cannot be null"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        return this.createManufactOrderScheduleServiceFromRequest(manufactOrderScheduleRequest.getStartDate(),
                manufactOrderScheduleRequest.getEndDate(), manufactOrderScheduleRequest.getScheduleTypeId());
    }

    // update a ProductStatus in the database
    public ManufactOrderSchedule updateManufactOrderSchedule(ManufactOrderScheduleRequest manufactOrderScheduleRequest,
            Long manufactOrderScheduleId) {

        if ( manufactOrderScheduleRequest.getStartDate() == null || manufactOrderScheduleRequest.getEndDate() == null) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01MOSS03", "Request exception",
                            Collections.singletonList("The startDate and endDate cannot be null"))));
        }

        if (manufactOrderScheduleRequest.getScheduleTypeId() == null) {
            throw new BadRequestException(new ErrorResponse(
                    new ErrorDetailResponse("C01MOSS04", "Request exception",
                            Collections.singletonList("The scheduleTypeId cannot be null"))));
        }
        
        
        return this.createManufactOrderScheduleServiceFromRequest(manufactOrderScheduleRequest.getStartDate(),
                manufactOrderScheduleRequest.getEndDate(), manufactOrderScheduleRequest.getScheduleTypeId());
    }

    public ManufactOrderSchedule createManufactOrderScheduleServiceFromRequest(LocalDate startDate, LocalDate endDate,
            Long scheduleTypeId) {

        if (scheduleTypeId != 5 && endDate == null) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "Request exception",
                    Collections.singletonList("The end date in manufacture order schedule is required"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        ManufactOrderScheduleType manufactOrderScheduleType = manufactOrderScheduleTypeService
                .findManufactOrderScheduleTypeById(scheduleTypeId);

        ManufactOrderSchedule manufactOrderSchedule = new ManufactOrderSchedule();
        manufactOrderSchedule.setManufactOrderScheduleType(manufactOrderScheduleType);
        manufactOrderSchedule.setStartsAt(startDate);
        if (endDate != null) {
            manufactOrderSchedule.setEndsAt(endDate);
        }
        manufactOrderScheduleRepository.save(manufactOrderSchedule);
        return manufactOrderSchedule;
    }

}
