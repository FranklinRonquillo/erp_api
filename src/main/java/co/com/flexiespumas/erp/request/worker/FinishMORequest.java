package co.com.flexiespumas.erp.request.worker;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class FinishMORequest {
    @Valid
    List<ResultProductRequest> resultProducts;

    public List<ResultProductRequest> getResultProducts() {
        return resultProducts;
    }

    public void setResultProducts(List<ResultProductRequest> resultProducts) {
        this.resultProducts = resultProducts;
    }
}
