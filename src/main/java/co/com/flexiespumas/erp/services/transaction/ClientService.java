package co.com.flexiespumas.erp.services.transaction;

import co.com.flexiespumas.erp.entities.transaction.Client;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.transaction.ClientRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    ClientRepository clientRepository;


    public Client createClient(NameRequest nameRequest) {
        Optional<Client> optionalClient = clientRepository.findByNameEqualsIgnoreCaseAndIsActiveTrue(nameRequest.getName());
        if (!optionalClient.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01CLI01", "Request exception",
                    Collections.singletonList("The client " + nameRequest.getName() + " already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        Client client = new Client();
        client.setName(nameRequest.getName());
        client.setActive(true);
        clientRepository.save(client);
        return client;
    }

    public List<Client> findAllClients() {
        return clientRepository.findAll();
    }

    public List<Client> findAllActiveClients() {
        return clientRepository.findAllByIsActiveTrue();
    }

//    @Transactional
    public Client findClientById(Long clientId) {
        Optional<Client> optionalClient = clientRepository.findByIdAndIsActiveTrue(clientId);
        if (optionalClient.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The client was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optionalClient.get();
    }

    public Client updateClient(NameRequest updateNameRequest, Long clientId) {
        Client client = this.findClientById(clientId);
        if (!client.getName().equals(updateNameRequest.getName())){
            Optional<Client> optionalClient = clientRepository.findByNameEqualsIgnoreCaseAndIsActiveTrue(updateNameRequest.getName());
            if (!optionalClient.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01CLI01", "Request exception",
                        Collections.singletonList("The client " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            client.setName(updateNameRequest.getName());
            clientRepository.save(client);
        }
        return client;
    }

    public Client deleteClientById(Long clientId) {
        Client client = this.findClientById(clientId);
        if (verifyUsingClient(clientId)){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01CLI02", "Request exception",
                    Collections.singletonList("The client cannot be deleted, it has assigned a transaction"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        client.setActive(false);
        clientRepository.save(client);
        return client;
    }

    public boolean verifyUsingClient(Long clientId){
        Optional<Client> client = clientRepository.verifyUsingClient(clientId);
        return !client.isEmpty();
    }
}
