package co.com.flexiespumas.erp.services.transaction;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.transaction.Bill;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.BillRepository;
import co.com.flexiespumas.erp.repositories.transaction.TransactionRepository;
import co.com.flexiespumas.erp.request.transaction.BillRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BillService {

    private final TransactionRepository transactionRepository;

    @Autowired
    BillRepository billRepository;
    @Autowired
    BillStatusService billStatusService;
    @Autowired
    ClientService clientService;
    @Autowired
    BillTypeService billTypeService;

    BillService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Bill> findAllBills() {
        return billRepository.findAll();
    }

    public Bill findBillById(Long billId) {
        Optional<Bill> optionalBill = billRepository.findById(billId);
        if (optionalBill.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The bill was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalBill.get();
    }

    public Bill createBill(BillRequest billRequest) {
        Bill bill = new Bill();
        bill.setCode(billRequest.getCode());
        bill.setDescription(billRequest.getDescription());
        bill.setIva(billRequest.getIva());
        bill.setDiscount(billRequest.getDiscount());
        bill.setClient(clientService.findClientById(billRequest.getClientId()));
        bill.setBillStatus(billStatusService.findBillStatusById(2L));
        bill.setBillType(billTypeService.findBillTypeById(billRequest.getBillTypeId()));
        bill.setTransaction(
                transactionRepository.findById(billRequest.getTransactionId())
                        .orElseThrow(() -> new RuntimeException("Transaction not found")));
        bill.setSubtotal(billRequest.getSubtotal());
        if (billRequest.getIva() == null || billRequest.getIva() == 0) {
            bill.setTotal(billRequest.getSubtotal());
        }
        else {
            bill.setTotal(billRequest.getSubtotal() + billRequest.getSubtotal() * billRequest.getIva() / 100);
        }
        billRepository.save(bill);
        return bill;
    }

    public Bill updateBill(BillRequest billRequest, Long billId) {
        Bill bill = this.findBillById(billId);
        bill.setCode(billRequest.getCode());
        bill.setDescription(billRequest.getDescription());
        bill.setIva(billRequest.getIva());
        bill.setDiscount(billRequest.getDiscount());
        bill.setClient(clientService.findClientById(billRequest.getClientId()));
        billRepository.save(bill);
        return bill;
    }

    public Bill updateStatusBill(Long billId) {
        Bill bill = this.findBillById(billId);
        if (bill.getBillStatus().getId().equals(2L)) {
            bill.setBillStatus(billStatusService.findBillStatusById(1L));
        } else {
            bill.setBillStatus(billStatusService.findBillStatusById(3L));
        }

        billRepository.save(bill);
        return bill;
    }

    public Bill deleteBillById(Long billId) {
        Bill bill = this.findBillById(billId);
        bill.setBillStatus(billStatusService.findBillStatusById(5L));
        billRepository.save(bill);
        return bill;
    }
}
