package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.transaction.TransactionStatus;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.TransactionStatusRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionStatusService {

    @Autowired
    TransactionStatusRepository transactionStatusRepository;

    public TransactionStatus createTransactionStatus(NameRequest nameRequest) {
        Optional<TransactionStatus> transactionStatusOptional = transactionStatusRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!transactionStatusOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01TST01", "Request exception",
                    Collections.singletonList("The transactionStatus " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        TransactionStatus transactionStatus = new TransactionStatus();
        transactionStatus.setName(nameRequest.getName());
        transactionStatusRepository.save(transactionStatus);
        return transactionStatus;
    }

    public List<TransactionStatus> findAllTransactionsStatus() {
        return transactionStatusRepository.findAll();
    }

    public TransactionStatus findTransactionStatusById(Long transactionStatusId) {
        Optional<TransactionStatus> transactionStatus = transactionStatusRepository.findById(transactionStatusId);
        if (transactionStatus.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The transactionStatus was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return transactionStatus.get();
    }

    public TransactionStatus updateTransactionStatus(NameRequest updateNameRequest, Long transactionStatusId) {
        TransactionStatus transactionStatus = this.findTransactionStatusById(transactionStatusId);
        if (!transactionStatus.getName().equalsIgnoreCase(updateNameRequest.getName())){
            Optional<TransactionStatus> transactionStatusOptional = transactionStatusRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!transactionStatusOptional.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TST01", "Request exception",
                        Collections.singletonList("The transactionStatus " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            transactionStatus.setName(updateNameRequest.getName());
            transactionStatusRepository.save(transactionStatus);
        }
        return transactionStatus;
    }


    public TransactionStatus deleteTransactionStatusById(Long transactionStatusId) {
        TransactionStatus transactionStatus = this.findTransactionStatusById(transactionStatusId);
        if (verifyUsingTransactionStatus(transactionStatusId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01TST02", "Request exception",
                    Collections.singletonList("The transactionStatus cannot be deleted, it has assigned a transaction"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        transactionStatusRepository.delete(transactionStatus);
        return transactionStatus;
    }

    public boolean verifyUsingTransactionStatus(Long transactionStatusId) {
        Optional<TransactionStatus> transactionStatus = transactionStatusRepository.verifyUsingTransactionStatus(transactionStatusId);
        return !transactionStatus.isEmpty();
    }
}
