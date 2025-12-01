package co.com.flexiespumas.erp.controllers.product;

import co.com.flexiespumas.erp.entities.product.MeasureUnit;
import co.com.flexiespumas.erp.request.inventory.MeasureUnitRequest;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.inventory.MeasureUnitService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/measurement-units")
public class MeasureUnitController {

    @Autowired
    MeasureUnitService measureUnitService;

    // Metodos GET

    /**
     * Find all active measure units default response.
     *
     * @return the active measure units
     */
    /*
     * Metodo utilizado para listar todos las unidades de medida activas existentes
     */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<MeasureUnit>> findAllActiveMeasureUnits() {
        return new DefaultResponse<>(measureUnitService.findAllActiveMeasureUnits());
    }

    /**
     * Find measure unit by id default response.
     *
     * @param measureUnitId the measure unit id
     * @return the measure unit
     */
    /*
     * Metodo utilizado para obtener el detalle de una unidad de medida por medio de
     * su Id
     */
    @GetMapping(path = "/{measureUnitId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<MeasureUnit> findMeasureUnitById(@PathVariable Long measureUnitId) {
        return new DefaultResponse<>(measureUnitService.findMeasureUnitById(measureUnitId));
    }

    /**
     * Verify using measure unit default response.
     *
     * @param measureUnitId the measure unit id
     * @return status
     */
    /* Metodo para verificar si la unidad de medida se encuentra en uso */
    @GetMapping(path = "/{measureUnitId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Boolean> verifyUsingMeasureUnit(@PathVariable Long measureUnitId) {
        return new DefaultResponse<>(measureUnitService.verifyUsingMeasureUnit(measureUnitId));
    }

    /**
     * Find measure unit by name default response.
     *
     * @param name
     * @return
     */
    /* Metodo utilizado para obtener una unidad de medida por medio de su nombre */
    // @GetMapping(path = "/getByName")
    // public DefaultResponse findMeasureUnitByName(@RequestParam String name) {
    // return new DefaultResponse(measureUnitService.findMeasureUnitByName(name));
    // }

    // Metodos POST

    /**
     * Create measure unit default response.
     *
     * @param measureUnitRequest the measure unit info request
     * @return the measure unit created
     */
    /* Metodo para registrar una nueva unidad de medida */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<MeasureUnit> createMeasureUnit(@Valid @RequestBody MeasureUnitRequest measureUnitRequest) {
        return new DefaultResponse<>(measureUnitService.createMeasureUnit(measureUnitRequest));
    }

    // Metodos PUT

    /**
     * Update measure unit default response.
     *
     * @param updateMeasureUnitRequest the update measure unit request
     * @param measureUnitId            the measure unit id
     * @return the measure unit updated
     */
    @PutMapping(path = "/{measureUnitId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<MeasureUnit> updateMeasureUnit(
            @Valid @RequestBody MeasureUnitRequest updateMeasureUnitRequest,
            @PathVariable Long measureUnitId) {
        return new DefaultResponse<>(measureUnitService.updateMeasureUnit(updateMeasureUnitRequest, measureUnitId));
    }

    // Metodos DELETE

    /**
     * Delete measure unit by id default response.
     *
     * @param measureUnitId the measure unit id
     * @return the measure unit deleted
     */
    /* Metodo para eliminar una unidad de medida existente por medio de su Id */
    @DeleteMapping(path = "/{measureUnitId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<MeasureUnit> deleteMeasureUnitById(@PathVariable Long measureUnitId) {
        return new DefaultResponse<>(measureUnitService.deleteMeasureUnitById(measureUnitId));
    }
}
