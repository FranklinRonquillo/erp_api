package co.com.flexiespumas.erp.services.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.transaction.BillStatus;
import co.com.flexiespumas.erp.repositories.transaction.BillStatusRepository;

@Service
public class BillStatusService {

    @Autowired
    BillStatusRepository billStatusRepository;

    public BillStatus findBillStatusById(Long billStatusId) {
        return billStatusRepository.findById(billStatusId)
                .orElseThrow(() -> new RuntimeException("BillStatus not found with id: " + billStatusId));
    }

}
