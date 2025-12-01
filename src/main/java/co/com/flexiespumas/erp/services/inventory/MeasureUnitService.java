package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.MeasureUnit;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.inventory.MeasureUnitRepository;
import co.com.flexiespumas.erp.request.inventory.MeasureUnitRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class MeasureUnitService {

    @Autowired
    MeasureUnitRepository measureUnitRepository;


    public MeasureUnit createMeasureUnit(MeasureUnitRequest measureUnitRequest) {
        Optional<MeasureUnit> measureUnitOptional = measureUnitRepository.findByNameEqualsIgnoreCase(measureUnitRequest.getName());
        if (!measureUnitOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MUN01", "Request exception",
                    Collections.singletonList("The MeasureUnit " + measureUnitRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        MeasureUnit measureUnit = new MeasureUnit();
        measureUnit.setName(measureUnitRequest.getName());
        measureUnit.setAbbr(measureUnitRequest.getAbbr());
        measureUnit.setActive(true);
        measureUnitRepository.save(measureUnit);
        return measureUnit;
    }

    public List<MeasureUnit> findAllActiveMeasureUnits() {
        return measureUnitRepository.findAllByIsActiveTrue();
    }

    public MeasureUnit findMeasureUnitById(Long id) {
        Optional<MeasureUnit> measureUnit = measureUnitRepository.findByIdAndIsActiveTrue(id);
        if (measureUnit.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The MeasureUnit was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return measureUnit.get();
    }

    public MeasureUnit findMeasureUnitByName(String name) {
        Optional<MeasureUnit> measureUnit = measureUnitRepository.findByNameEqualsIgnoreCase(name);
        if (measureUnit.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR02", "NotFound exception",
                    Collections.singletonList("The MeasureUnit " + name + " was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return measureUnit.get();
    }

    public MeasureUnit deleteMeasureUnitById(Long measureUnitId) {
        MeasureUnit measureUnit = this.findMeasureUnitById(measureUnitId);
        if (verifyUsingMeasureUnit(measureUnitId)) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MUN02", "Request exception",
                    Collections.singletonList("The measure unit cannot be deleted, it has assigned users"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        measureUnit.setActive(false);
        measureUnitRepository.save(measureUnit);
        return measureUnit;
    }

    public MeasureUnit updateMeasureUnit(MeasureUnitRequest updateMeasureUnitRequest, Long measureUnitId) {

        if (measureUnitId == 1) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MUN03", "Request exception",
                    Collections.singletonList("You do not have permissions to update this measure unit"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        MeasureUnit measureUnit = this.findMeasureUnitById(measureUnitId);

        if (updateMeasureUnitRequest.getName().equals(measureUnit.getName()) &&
                !measureUnit.getAbbr().equals(updateMeasureUnitRequest.getAbbr())) {
            measureUnit.setAbbr(updateMeasureUnitRequest.getAbbr());
        } else if (!updateMeasureUnitRequest.getName().equals(measureUnit.getName()) &&
                !measureUnit.getAbbr().equals(updateMeasureUnitRequest.getAbbr())) {
            Optional<MeasureUnit> optionalNewMeasureUnitRequest = measureUnitRepository.findByNameEqualsIgnoreCase(updateMeasureUnitRequest.getName());
            if (!optionalNewMeasureUnitRequest.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MUN01", "Request exception",
                        Collections.singletonList("The MeasureUnit " + updateMeasureUnitRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            measureUnit.setAbbr(updateMeasureUnitRequest.getAbbr());
            measureUnit.setName(updateMeasureUnitRequest.getName());
        } else if (!updateMeasureUnitRequest.getName().equals(measureUnit.getName()) &&
                measureUnit.getAbbr().equals(updateMeasureUnitRequest.getAbbr())) {
            Optional<MeasureUnit> optionalNewMeasureUnitRequest = measureUnitRepository.findByNameEqualsIgnoreCase(updateMeasureUnitRequest.getName());
            if (!optionalNewMeasureUnitRequest.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MUN01", "Request exception",
                        Collections.singletonList("The MeasureUnit " + updateMeasureUnitRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            measureUnit.setName(updateMeasureUnitRequest.getName());
        }
        measureUnitRepository.save(measureUnit);

        return measureUnit;
    }

    public boolean verifyUsingMeasureUnit(Long measureUnitId) {
        Optional<MeasureUnit> measureUnit = measureUnitRepository.verifyUsingMeasureUnit(measureUnitId);
        return !measureUnit.isEmpty();
    }
}
