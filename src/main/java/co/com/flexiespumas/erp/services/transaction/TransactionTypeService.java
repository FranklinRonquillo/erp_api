package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.transaction.TransactionType;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.TransactionTypeRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionTypeService {

    @Autowired
    TransactionTypeRepository transactionTypeRepository;

    public TransactionType createTransactionType(NameRequest nameRequest) {
        Optional<TransactionType> transactionTypeOptional = transactionTypeRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!transactionTypeOptional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01TTY01", "Request exception",
                    Collections.singletonList("The transactionType " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        TransactionType transactionType = new TransactionType();
        transactionType.setName(nameRequest.getName());
        transactionTypeRepository.save(transactionType);
        return transactionType;
    }

    public List<TransactionType> findAllTransactionTypes() {
        return transactionTypeRepository.findAll();
    }

    public TransactionType findTransactionTypeById(Long transactionTypeId) {
        Optional<TransactionType> transactionTypeOptional = transactionTypeRepository.findById(transactionTypeId);
        if (transactionTypeOptional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The transactionType was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return transactionTypeOptional.get();
    }

    public TransactionType updateTransactionType(NameRequest updateNameRequest, Long transactionTypeId) {
        TransactionType transactionType = this.findTransactionTypeById(transactionTypeId);
        if (!transactionType.getName().equals(updateNameRequest.getName())){
            Optional<TransactionType> transactionTypeOptional = transactionTypeRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!transactionTypeOptional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01TTY01", "Request exception",
                        Collections.singletonList("The transactionType " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            transactionType.setName(updateNameRequest.getName());
            transactionTypeRepository.save(transactionType);
        }
        return transactionType;
    }

    public TransactionType deleteTransactionTypeById(Long transactionTypeId) {
        TransactionType transactionType = this.findTransactionTypeById(transactionTypeId);
        if (verifyUsingTransactionType(transactionTypeId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01TTY02", "Request exception",
                    Collections.singletonList("The transactionType cannot be deleted, it has assigned a transaction"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        transactionTypeRepository.delete(transactionType);
        return transactionType;
    }

    public boolean verifyUsingTransactionType(Long transactionTypeId) {
        Optional<TransactionType> transactionType = transactionTypeRepository.verifyUsingTransactionType(transactionTypeId);
        return !transactionType.isEmpty();
    }
}
