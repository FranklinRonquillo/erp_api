package co.com.flexiespumas.erp.controllers.transaction;

import co.com.flexiespumas.erp.entities.transaction.Client;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.transaction.ClientService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    ClientService clientService;

    // Metodos GET

    /**
     * Find all active clients default response.
     *
     * @return
     */
    /* Metodo utilizado para listar todos los clientes activos existentes */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Client>> findAllClients() {
        return new DefaultResponse<>(clientService.findAllActiveClients());
    }

    /**
     * Find client by id default response.
     *
     * @param clientId the client id
     * @return
     */
    /* Metodo utilizado para obtener el detalle de un cliente por medio de su Id */
    @GetMapping(path = "/{clientId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Client> findClientById(@PathVariable Long clientId) {
        return new DefaultResponse<>(clientService.findClientById(clientId));
    }

    // Metodos POST

    /**
     * Create client default response.
     *
     * @param nameRequest the client info request
     * @return
     */
    /* Metodo para registrar un nuevo cliente */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Client> createClient(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(clientService.createClient(nameRequest));
    }

    // Metodos PUT

    /**
     * Update client default response.
     *
     * @param updateNameRequest the update client request
     * @param clientId          the client id
     * @return
     */
    /* Metodo para actualizar un cliente existente por su Id */
    @PutMapping(path = "/{clientId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Client> updateClient(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long clientId) {
        return new DefaultResponse<>(clientService.updateClient(updateNameRequest, clientId));
    }

    // Metodos DELETE

    /**
     * Delete client by id default response.
     *
     * @param clientId the client id
     * @return
     */
    /* Metodo para eliminar un cliente existente por medio de su Id */
    @DeleteMapping(path = "/{clientId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Client> deleteClientById(@PathVariable Long clientId) {
        return new DefaultResponse<>(clientService.deleteClientById(clientId));
    }
}
