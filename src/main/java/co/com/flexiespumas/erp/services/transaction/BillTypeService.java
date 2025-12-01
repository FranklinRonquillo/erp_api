package co.com.flexiespumas.erp.services.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.transaction.BillType;
import co.com.flexiespumas.erp.repositories.transaction.BillTypeRepository;

@Service
public class BillTypeService {

    @Autowired
    BillTypeRepository billTypeRepository;

    public BillType findBillTypeById(Long billTypeId) {
        return billTypeRepository.findById(billTypeId)
                .orElseThrow(() -> new RuntimeException("BillType not found with id: " + billTypeId));
    }

}
