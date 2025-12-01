package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderStatus;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderStatusRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ManufactOrderStatusService {

    @Autowired
    ManufactOrderStatusRepository manufactOrderStatusRepository;

    public List<ManufactOrderStatus> findAllManufactOrderStatus() {
        return manufactOrderStatusRepository.findAllByIsActiveTrue();
    }

    public ManufactOrderStatus findManufactOrderStatusById(Long manufactOrderStatusId) {
        Optional<ManufactOrderStatus> optional = manufactOrderStatusRepository.findByIdAndIsActiveTrue(manufactOrderStatusId);
        if (optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The manufacture order type was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    public ManufactOrderStatus createManufactOrderStatus(NameRequest nameRequest) {
        Optional<ManufactOrderStatus> optional = manufactOrderStatusRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOST01", "NotFound exception",
                    Collections.singletonList("The manufactureOrderStatus " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ManufactOrderStatus manufactOrderStatus = new ManufactOrderStatus();
        manufactOrderStatus.setName(nameRequest.getName());
        manufactOrderStatus.setActive(true);
        manufactOrderStatusRepository.save(manufactOrderStatus);
        return manufactOrderStatus;
    }

    public ManufactOrderStatus updateManufactOrderStatus(NameRequest nameRequest, Long manufactOrderStatusId) {
        ManufactOrderStatus manufactOrderStatus = this.findManufactOrderStatusById(manufactOrderStatusId);
        if (!manufactOrderStatus.getName().equals(nameRequest.getName())){
            Optional<ManufactOrderStatus> optional = manufactOrderStatusRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
            if (!optional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01MOST01", "NotFound exception",
                        Collections.singletonList("The manufactureOrderStatus " + nameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            manufactOrderStatus.setName(nameRequest.getName());
            manufactOrderStatusRepository.save(manufactOrderStatus);
        }
        return manufactOrderStatus;
    }

    public ManufactOrderStatus deleteManufactOrderStatusById(Long manufactOrderStatusId) {
        if (this.verifyUsingManufactOrderStatus(manufactOrderStatusId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOST02", "Request exception",
                    Collections.singletonList("The manufacture Order Status cannot be deleted, it has assigned manufacture Orders"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ManufactOrderStatus manufactOrderStatus = this.findManufactOrderStatusById(manufactOrderStatusId);
        manufactOrderStatus.setActive(false);
        manufactOrderStatusRepository.save(manufactOrderStatus);
        return manufactOrderStatus;
    }

    public boolean verifyUsingManufactOrderStatus(Long manufactOrderStatusId){
        Optional<ManufactOrderStatus> manufactOrderStatus = manufactOrderStatusRepository.verifyUsingManufactOrderStatus(manufactOrderStatusId);
        return !manufactOrderStatus.isEmpty();
    }
}
