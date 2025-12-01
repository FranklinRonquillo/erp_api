package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.transaction.Provider;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.ProviderRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProviderService {

    @Autowired
    ProviderRepository providerRepository;

    public Provider createProvider(NameRequest nameRequest) {
        Optional<Provider> optionalProvider = providerRepository.findByNameEqualsIgnoreCaseAndIsActiveTrue(nameRequest.getName());
        if (!optionalProvider.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PRV01", "Request exception",
                    Collections.singletonList("The provider " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        Provider provider = new Provider();
        provider.setName(nameRequest.getName());
        provider.setActive(true);
        providerRepository.save(provider);
        return provider;
    }

    public List<Provider> findAllProviders() {
        return providerRepository.findAll();
    }

    public List<Provider> findAllActiveProviders() {
        return providerRepository.findAllByIsActiveTrue();
    }

    public Provider findProviderById(Long providerId) {
        Optional<Provider> optionalProvider = providerRepository.findByIdAndIsActiveTrue(providerId);
        if (optionalProvider.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The provider was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalProvider.get();
    }

    public Provider updateProvider(NameRequest updateNameRequest, Long providerId) {
        Provider provider = this.findProviderById(providerId);
        if (!provider.getName().equals(updateNameRequest.getName())){
            Optional<Provider> optionalProvider = providerRepository.findByNameEqualsIgnoreCaseAndIsActiveTrue(updateNameRequest.getName());
            if (!optionalProvider.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PRV01", "Request exception",
                        Collections.singletonList("The provider " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            provider.setName(updateNameRequest.getName());
            providerRepository.save(provider);
        }
        return provider;

    }

    public Provider deleteProviderById(Long providerId) {
        Provider provider = this.findProviderById(providerId);
        if (verifyUsingProvider(providerId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PRV02", "Request exception",
                    Collections.singletonList("The provider cannot be deleted, it has assigned a transaction"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        provider.setActive(false);
        providerRepository.save(provider);
        return provider;
    }

    public boolean verifyUsingProvider(Long providerId){
        Optional<Provider> provider = providerRepository.verifyUsingProvider(providerId);
        return !provider.isEmpty();
    }
}
