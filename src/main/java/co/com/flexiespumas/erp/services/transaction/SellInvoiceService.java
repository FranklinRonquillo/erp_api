package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.transaction.SellInvoice;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.SellInvoiceRepository;
import co.com.flexiespumas.erp.request.CodeRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class SellInvoiceService {

    @Autowired
    SellInvoiceRepository sellInvoiceRepository;
    public SellInvoice createSellInvoice(CodeRequest codeRequest) {
        Optional<SellInvoice> sellInvoiceOptional = sellInvoiceRepository.findByCodeEqualsIgnoreCaseAndIsActiveTrue(codeRequest.getCode());
        if (!sellInvoiceOptional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01SIV01", "Request exception",
                    Collections.singletonList("The sellInvoice " + codeRequest.getCode() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        SellInvoice sellInvoice = new SellInvoice();
        sellInvoice.setCode(codeRequest.getCode());
        sellInvoice.setActive(true);
        sellInvoiceRepository.save(sellInvoice);
        return sellInvoice;
    }

    public List<SellInvoice> findAllActiveSellInvoices() {
        return sellInvoiceRepository.findAllByIsActiveTrue();
    }

    public SellInvoice findSellInvoiceById(Long sellInvoiceId) {
        Optional<SellInvoice> sellInvoiceOptional = sellInvoiceRepository.findByIdAndIsActiveTrue(sellInvoiceId);
        if (sellInvoiceOptional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The sellInvoice was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return sellInvoiceOptional.get();
    }

    public SellInvoice updateSellInvoice(CodeRequest updateCodeRequest, Long sellInvoiceId) {
        SellInvoice sellInvoice = this.findSellInvoiceById(sellInvoiceId);
        if (!sellInvoice.getCode().equalsIgnoreCase(updateCodeRequest.getCode())){
            Optional<SellInvoice> sellInvoiceOptional = sellInvoiceRepository.findByCodeEqualsIgnoreCaseAndIsActiveTrue(updateCodeRequest.getCode());
            if (!sellInvoiceOptional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01SIV01", "Request exception",
                        Collections.singletonList("The sellInvoice " + updateCodeRequest.getCode() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            sellInvoice.setCode(updateCodeRequest.getCode());
            sellInvoiceRepository.save(sellInvoice);
        }
        return sellInvoice;
    }

    public SellInvoice deleteSellInvoiceById(Long sellInvoiceId) {
        SellInvoice sellInvoice = this.findSellInvoiceById(sellInvoiceId);
        if (verifyUsingSellInvoice(sellInvoiceId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01SIV02", "Request exception",
                    Collections.singletonList("The sellInvoice cannot be deleted, it has assigned a transaction"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        sellInvoice.setActive(false);
        sellInvoiceRepository.save(sellInvoice);
        return sellInvoice;
    }

    public boolean verifyUsingSellInvoice(Long sellInvoiceId) {
        Optional<SellInvoice> sellInvoiceOptional = sellInvoiceRepository.verifyUsingSellInvoice(sellInvoiceId);
        return !sellInvoiceOptional.isEmpty();
    }
}
