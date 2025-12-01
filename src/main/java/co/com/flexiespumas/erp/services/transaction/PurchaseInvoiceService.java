package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.transaction.PurchaseInvoice;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.PurchaseInvoiceRepository;
import co.com.flexiespumas.erp.request.CodeRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PurchaseInvoiceService {

    @Autowired
    PurchaseInvoiceRepository purchaseInvoiceRepository;

    public PurchaseInvoice createPurchaseInvoice(CodeRequest codeRequest) {
        Optional<PurchaseInvoice> purchaseInvoiceOptional = purchaseInvoiceRepository
                .findByCodeEqualsIgnoreCaseAndIsActiveTrue(codeRequest.getCode());
        if (!purchaseInvoiceOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PIV01", "Request exception",
                    Collections.singletonList("The purchaseInvoice " + codeRequest.getCode() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        PurchaseInvoice purchaseInvoice = new PurchaseInvoice();
        purchaseInvoice.setCode(codeRequest.getCode());
        purchaseInvoice.setActive(true);
        purchaseInvoiceRepository.save(purchaseInvoice);
        return purchaseInvoice;
    }

    public List<PurchaseInvoice> findAllActivePurchaseInvoices() {
        return purchaseInvoiceRepository.findAllByIsActiveTrue();
    }

    public PurchaseInvoice findPurchaseInvoiceById(Long purchaseInvoiceId) {
        Optional<PurchaseInvoice> purchaseInvoiceOptional = purchaseInvoiceRepository
                .findByIdAndIsActiveTrue(purchaseInvoiceId);
        if (purchaseInvoiceOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The purchaseInvoice was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return purchaseInvoiceOptional.get();
    }

    public PurchaseInvoice updatePurchaseInvoice(CodeRequest updateCodeRequest, Long purchaseInvoiceId) {
        PurchaseInvoice purchaseInvoice = this.findPurchaseInvoiceById(purchaseInvoiceId);
        if (!purchaseInvoice.getCode().equalsIgnoreCase(updateCodeRequest.getCode())) {
            Optional<PurchaseInvoice> purchaseInvoiceOptional = purchaseInvoiceRepository
                    .findByCodeEqualsIgnoreCaseAndIsActiveTrue(updateCodeRequest.getCode());
            if (!purchaseInvoiceOptional.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PIV01", "Request exception",
                        Collections.singletonList(
                                "The purchaseInvoice " + updateCodeRequest.getCode() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            purchaseInvoice.setCode(updateCodeRequest.getCode());
            purchaseInvoiceRepository.save(purchaseInvoice);
        }
        return purchaseInvoice;
    }

    public PurchaseInvoice deletePurchaseInvoiceById(Long purchaseInvoiceId) {
        PurchaseInvoice purchaseInvoice = this.findPurchaseInvoiceById(purchaseInvoiceId);
        if (verifyUsingPurchaselInvoice(purchaseInvoiceId)) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PIV02", "Request exception",
                    Collections.singletonList("The purchaseInvoice cannot be deleted, it has assigned a transaction"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        purchaseInvoice.setActive(false);
        purchaseInvoiceRepository.save(purchaseInvoice);
        return purchaseInvoice;
    }

    public boolean verifyUsingPurchaselInvoice(Long purchaseInvoiceId) {
        Optional<PurchaseInvoice> purchaseInvoice = purchaseInvoiceRepository
                .verifyUsingPurchaseInvoice(purchaseInvoiceId);
        return !purchaseInvoice.isEmpty();
    }
}
