package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProdStatus;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderProdStatusRepository;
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
public class ManufactOrderProdStatusService {

    @Autowired
    ManufactOrderProdStatusRepository manufactOrderProdStatusRepository;

    public List<ManufactOrderProdStatus> findAllManufactOrderProdStatus() {
        return manufactOrderProdStatusRepository.findAllByIsActiveTrue();
    }

    public ManufactOrderProdStatus findManufactOrderProdStatusById(Long manufactOrderProdStatusId) {
        Optional<ManufactOrderProdStatus> optional = manufactOrderProdStatusRepository.findByIdAndIsActiveTrue(manufactOrderProdStatusId);
        if (optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The manufacture order product status was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    @Transactional
    public ManufactOrderProdStatus createManufactOrderProdStatus(NameRequest nameRequest) {
        Optional<ManufactOrderProdStatus> optional = manufactOrderProdStatusRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01IVAF01", "Request exception",
                    Collections.singletonList("The manufacture order product status " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ManufactOrderProdStatus manufactOrderProdStatus = new ManufactOrderProdStatus();
        manufactOrderProdStatus.setName(nameRequest.getName());
        manufactOrderProdStatus.setActive(true);
        manufactOrderProdStatusRepository.save(manufactOrderProdStatus);
        return manufactOrderProdStatus;
    }

    public ManufactOrderProdStatus updateManufactOrderProdStatus(NameRequest nameRequest, Long manufactOrderProdStatusId) {
        ManufactOrderProdStatus manufactOrderProdStatus = this.findManufactOrderProdStatusById(manufactOrderProdStatusId);
        if (!manufactOrderProdStatus.getName().equals(nameRequest.getName())){
            Optional<ManufactOrderProdStatus> optional = manufactOrderProdStatusRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
            if (!optional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01IVAF01", "Request exception",
                        Collections.singletonList("The manufacture order product status " + nameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            manufactOrderProdStatus.setName(nameRequest.getName());
            manufactOrderProdStatusRepository.save(manufactOrderProdStatus);
        }
        return manufactOrderProdStatus;
    }

    public ManufactOrderProdStatus deleteManufactOrderProdStatusById(Long manufactOrderProdStatusId) {
        if (this.verifyUsingManufactOrderProdStatus(manufactOrderProdStatusId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01MOPST02", "Request exception",
                    Collections.singletonList("The manufacture order product status cannot be deleted, it has assigned manufacture order products"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        ManufactOrderProdStatus manufactOrderProdStatus = this.findManufactOrderProdStatusById(manufactOrderProdStatusId);
        manufactOrderProdStatus.setActive(false);
        manufactOrderProdStatusRepository.save(manufactOrderProdStatus);
        return manufactOrderProdStatus;
    }

    public boolean verifyUsingManufactOrderProdStatus(Long manufactOrderProdStatusId){
        Optional<ManufactOrderProdStatus> optional = manufactOrderProdStatusRepository.verifyUsingManufactOrderProdStatus(manufactOrderProdStatusId);
        return !optional.isEmpty();
    }
}
