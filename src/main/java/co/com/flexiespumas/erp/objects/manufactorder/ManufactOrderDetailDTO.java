package co.com.flexiespumas.erp.objects.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ManufactOrderDetailDTO {
    private ManufactOrderDTO manufactOrder;
    private List<ManufactOrderProductDTO> ingredients;

    private Boolean hasChanged;
    private List<MOProdChangeDTO> changes;

    public ManufactOrderDetailDTO(ManufactOrder manufactOrder) {
        this.manufactOrder = new ManufactOrderDTO(manufactOrder);
    }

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
}
