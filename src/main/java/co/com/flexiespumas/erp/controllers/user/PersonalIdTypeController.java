package co.com.flexiespumas.erp.controllers.user;

import co.com.flexiespumas.erp.entities.user.PersonalIdType;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.user.PersonalIdTypeService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * The type Personal id type controller.
 */
@RestController
@RequestMapping("/personal-id-types")
public class PersonalIdTypeController {

    /**
     * The Personal id type service.
     */
    @Autowired
    PersonalIdTypeService personalIdTypeService;

    // Metodos GET

    /**
     * Find all personal id types default response.
     *
     * @return personal id type list
     */
    /*
     * Metodo para listar todos los tipos de identificacion personal que se
     * encuentren registrados
     */
    @GetMapping(value = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<PersonalIdType>> findAllPersonalIdTypes() {
        return new DefaultResponse<>(personalIdTypeService.findAllPersonalIdTypes());
    }

    /**
     * Find personal id type by id default response.
     *
     * @param personalIdTypeId the personal id type id
     * @return personal id type
     */
    /*
     * Metodo para buscar el detallado de un tipo de identificacion personal
     * mediante su Id
     */
    @GetMapping(value = "/{personalIdTypeId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PersonalIdType> findPersonalIdTypeById(@PathVariable Long personalIdTypeId) {
        return new DefaultResponse<>(personalIdTypeService.findPersonalIdTypeById(personalIdTypeId));
    }

    // Metodos POST

    /**
     * Create personal id type default response.
     *
     * @param nameRequest the name request
     * @return personal id type
     */
    /* Metodo para registrar un nuevo tipo de identificacion personal */
    @PostMapping(value = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PersonalIdType> createPersonalIdType(@Valid @RequestBody NameRequest nameRequest) {
        return new DefaultResponse<>(personalIdTypeService.createPersonalIdType(nameRequest));
    }

    // Metodos PUT

    /**
     * Update personal id type default response.
     *
     * @param updateNameRequest the update name request
     * @param personalIdTypeId  the personal id type id
     * @return personal id Type
     */
    /* Metodo para actualizar un tipo de identificacion personal existente */
    @PutMapping(value = "/{personalIdTypeId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<PersonalIdType> updatePersonalIdType(@Valid @RequestBody NameRequest updateNameRequest,
            @PathVariable Long personalIdTypeId) {
        return new DefaultResponse<>(personalIdTypeService.updatePersonalIdType(updateNameRequest, personalIdTypeId));
    }

}
