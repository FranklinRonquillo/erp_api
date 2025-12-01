package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.InventoryAffection;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.manufactorder.InventoryAffectionRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryAffectionService {

    @Autowired
    InventoryAffectionRepository inventoryAffectionRepository;

    public List<InventoryAffection> findAllInventoryAffections() {
        return inventoryAffectionRepository.findAllByIsActiveTrue();
    }

    public InventoryAffection findInventoryAffectionById(Long inventoryAffectionId) {
        Optional<InventoryAffection> optional = inventoryAffectionRepository.findByIdAndIsActiveTrue(inventoryAffectionId);
        if (optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The inventory affection was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    public InventoryAffection createInventoryAffection(NameRequest nameRequest) {
        Optional<InventoryAffection> optional = inventoryAffectionRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01IVAF01", "Request exception",
                    Collections.singletonList("The inventory affection " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        InventoryAffection inventoryAffection = new InventoryAffection();
        inventoryAffection.setName(nameRequest.getName());
        inventoryAffection.setActive(true);
        inventoryAffectionRepository.save(inventoryAffection);
        return inventoryAffection;
    }

    public InventoryAffection updateInventoryAffection(NameRequest nameRequest, Long inventoryAffectionId) {
        InventoryAffection inventoryAffection = this.findInventoryAffectionById(inventoryAffectionId);
        if (!inventoryAffection.getName().equals(nameRequest.getName())){
            Optional<InventoryAffection> optional = inventoryAffectionRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
            if (!optional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01IVAF01", "Request exception",
                        Collections.singletonList("The inventory affection " + nameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            inventoryAffection.setName(nameRequest.getName());
            inventoryAffectionRepository.save(inventoryAffection);
        }
        return inventoryAffection;
    }

    public InventoryAffection deleteInventoryAffectionById(Long inventoryAffectionId) {
        if (this.verifyUsingInventoryAffection(inventoryAffectionId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01IVAF02", "Request exception",
                    Collections.singletonList("The inventory affection cannot be deleted, it has assigned manufacture Orders"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        InventoryAffection inventoryAffection = this.findInventoryAffectionById(inventoryAffectionId);
        inventoryAffection.setActive(false);
        inventoryAffectionRepository.save(inventoryAffection);
        return inventoryAffection;
    }

    public boolean verifyUsingInventoryAffection(Long inventoryAffectionId){
        Optional<InventoryAffection> inventoryAffection = inventoryAffectionRepository.verifyUsingInventoryAffection(inventoryAffectionId);
        return !inventoryAffection.isEmpty();
    }
}
