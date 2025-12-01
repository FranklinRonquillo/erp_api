package co.com.flexiespumas.erp.objects.worker;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderTransition;
import co.com.flexiespumas.erp.objects.manufactorder.MOProdChangeDTO;
import co.com.flexiespumas.erp.objects.manufactorder.ManufactOrderDTO;
import co.com.flexiespumas.erp.objects.manufactorder.ManufactOrderProductDTO;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ManufactOrderDetailWorkerDTO {
    public ManufactOrderDTO getManufactOrder() {
        return manufactOrder;
    }
    public void setManufactOrder(ManufactOrderDTO manufactOrder) {
        this.manufactOrder = manufactOrder;
    }
    public List<ManufactOrderProductDTO> getIngredients() {
        return ingredients;
    }
    public void setIngredients(List<ManufactOrderProductDTO> ingredients) {
        this.ingredients = ingredients;
    }
    public List<ManufactOrderTransition> getTransitions() {
        return transitions;
    }
    public void setTransitions(List<ManufactOrderTransition> transitions) {
        this.transitions = transitions;
    }
    public List<ResultProductDTO> getResultProducts() {
        return resultProducts;
    }
    public void setResultProducts(List<ResultProductDTO> resultProducts) {
        this.resultProducts = resultProducts;
    }
    public Boolean getHasChanged() {
        return hasChanged;
    }
    public void setHasChanged(Boolean hasChanged) {
        this.hasChanged = hasChanged;
    }
    public List<MOProdChangeDTO> getChanges() {
        return changes;
    }
    public void setChanges(List<MOProdChangeDTO> changes) {
        this.changes = changes;
    }
    private ManufactOrderDTO manufactOrder;
    private List<ManufactOrderProductDTO> ingredients;
    private List<ManufactOrderTransition> transitions;
    private List<ResultProductDTO> resultProducts;

    private Boolean hasChanged;
    private List<MOProdChangeDTO> changes;
    public ManufactOrderDetailWorkerDTO(ManufactOrder manufactOrder) {
        this.manufactOrder = new ManufactOrderDTO(manufactOrder);
    }
}
