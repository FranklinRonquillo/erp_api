package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProdStatus;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderProduct;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderProdRepository;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.inventory.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ManufactOrderProductService {

    @Autowired
    ManufactOrderProdRepository manufactOrderProdRepository;

    @Autowired
    ManufactOrderProdStatusService manufactOrderProdStatusService;

    @Autowired
    ProductService productService;

    // @Transactional
    // public ManufactOrderProduct aggregateManufactOrderProducts(ManufactOrderType
    // manufactOrderType,
    // ManufactOrder manufactOrder,
    // Product product,
    // FormulaStep formulaStep,
    // CutFormulaGroup cutFormulaGroup,
    // Long manufactOrderProdStatusId,
    // int quantity) {
    //
    // ManufactOrderProduct manufactOrderProduct = new ManufactOrderProduct();
    // manufactOrderProduct.setManufactOrder(manufactOrder);
    // manufactOrderProduct.setProduct(product);
    // manufactOrderProduct.setManufactOrderProdStatus(manufactOrderProdStatusService.findManufactOrderProdStatusById(manufactOrderProdStatusId));
    // manufactOrderProduct.setQuantity(quantity);
    //
    // if (manufactOrderType.getId() == 1){
    // manufactOrderProduct.setFormulaStep(formulaStep);
    // }else {
    // manufactOrderProduct.setCutFormulaGroup(cutFormulaGroup);
    // }
    // manufactOrderProdRepository.save(manufactOrderProduct);
    // return manufactOrderProduct;
    // }

    @Transactional
    public List<ManufactOrderProduct> fillManufactOrderProducts(
            ManufactOrder manufactOrder,
            HashMap<Long, Double> verifyProd) {

        List<ManufactOrderProduct> products = manufactOrderProdRepository
                .findAllByManufactOrder(manufactOrder);

        for (ManufactOrderProduct moProduct : products) {
            verifyProd.merge(moProduct.getProduct().getId(),
                    moProduct.getQuantity(),
                    Double::sum);
        }
        return products;
    }

    @Transactional
    public void aggregateAllManufactOrderProducts(List<ManufactOrderProduct> manufactOrderProductList) {
        manufactOrderProdRepository.saveAll(manufactOrderProductList);
    }

    public List<ManufactOrderProduct> findAllManufactProductsByManufactureOrder(ManufactOrder manufactOrder) {
        return manufactOrderProdRepository.findAllByManufactOrder(manufactOrder);
    }

    public ManufactOrderProdStatus findManufactOrderStatusById(Long mOProdStatusId) {
        return manufactOrderProdStatusService.findManufactOrderProdStatusById(mOProdStatusId);
    }

    @Transactional
    public ManufactOrderProduct updateManufacturedFrom(ManufactOrder manufactOrder, Long manufactOrderProductId) {
        ManufactOrderProduct manufactOrderProduct = this.findManufactOrderProductById(manufactOrderProductId);
        manufactOrderProduct.setManufactOrderPreviousProdStatus(manufactOrderProduct.getManufactOrderProdStatus());
        manufactOrderProduct
                .setManufactOrderProdStatus(manufactOrderProdStatusService.findManufactOrderProdStatusById(7L));
        manufactOrderProduct.setManufactFrom(manufactOrder);
        manufactOrderProduct.setManufactFromChange(true);
        manufactOrderProdRepository.save(manufactOrderProduct);
        return manufactOrderProduct;
    }

    public ManufactOrderProduct findManufactOrderProductById(Long manufactOrderProductId) {
        Optional<ManufactOrderProduct> optional = manufactOrderProdRepository.findById(manufactOrderProductId);
        if (optional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The manufactOrderProduct was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return optional.get();
    }

    @Transactional
    public void updateAndAggregateAllManufactOrderProducts(
            Long manufactOrderTypeId,
            List<ManufactOrderProduct> manufactOrderProductList) {

        if (!manufactOrderProductList.isEmpty()) {
            for (ManufactOrderProduct prod : manufactOrderProductList) {
                Optional<ManufactOrderProduct> optional = manufactOrderProdRepository
                        .findByManufactOrderAndProduct(
                                prod.getManufactOrder(),
                                prod.getProduct());
                this.verifyAndUpdateManufactOrderProduct(optional, prod);
            }
        }
    }

    @Transactional
    public void verifyAndUpdateManufactOrderProduct(Optional<ManufactOrderProduct> optional,
            ManufactOrderProduct prodVerify) {
        if (!optional.isEmpty()) {
            boolean validateChange = false;

            /* Verifica si se actualizo Manufact From */
            if ((prodVerify.getManufactFrom() != null && optional.get().getManufactFrom() != null)
                    && !prodVerify.getManufactFrom().equals(optional.get().getManufactFrom())) {
                optional.get().setManufactFrom(prodVerify.getManufactFrom());
                validateChange = true;
                // } else if (prodVerify.getManufactFrom() == null &&
                // optional.get().getManufactFrom() != null) {
                // optional.get().setManufactFrom(null);
                // validateChange = true;
            } else if (prodVerify.getManufactFrom() != null && optional.get().getManufactFrom() == null) {
                optional.get().setManufactFrom(prodVerify.getManufactFrom());
                validateChange = true;
            }

            /* Verifica el manufact prod status */
            if (optional.get().getManufactOrderProdStatus().getId() != 6L
                    && optional.get().getManufactOrderProdStatus().getId() != 7L) {
                if (optional.get().getParentProduct() == null) {
                    if (!prodVerify.getManufactOrderProdStatus().equals(optional.get().getManufactOrderProdStatus())) {
                        optional.get().setManufactOrderProdStatus(prodVerify.getManufactOrderProdStatus());
                        validateChange = true;
                    }
                }
            }

            /* Verifica si cambio el producto */
            if (optional.get().getProduct().equals(prodVerify.getProduct())) {
                optional.get().setProduct(prodVerify.getProduct());
            }

            /* Verifica la quantity */
            if (!prodVerify.getQuantity().equals(optional.get().getQuantity())) {
                optional.get().setQuantity(prodVerify.getQuantity());
                validateChange = true;
            }

            /* Verifica el parent product */
            if ((prodVerify.getParentProduct() != null && optional.get().getParentProduct() != null)
                    && prodVerify.getParentProduct().equals(optional.get().getParentProduct())) {
                optional.get().setParentProduct(prodVerify.getParentProduct());
                validateChange = true;
            } else if (prodVerify.getParentProduct() == null && optional.get().getParentProduct() != null) {
                optional.get().setParentProduct(null);
                validateChange = true;
            } else if (prodVerify.getParentProduct() != null && optional.get().getParentProduct() == null) {
                optional.get().setParentProduct(prodVerify.getParentProduct());
                validateChange = true;
            }

            if (validateChange) {
                manufactOrderProdRepository.save(optional.get());
            }
        } else {
            manufactOrderProdRepository.save(prodVerify);
        }
    }

    @Transactional
    public void updateManufactOrderProductDetails(ManufactOrderProduct manufactOrderProduct) {
        manufactOrderProdRepository.save(manufactOrderProduct);
    }

    public List<ManufactOrderProduct> findAllMaufactOrderProdAlternatives(ManufactOrder manufactOrder) {
        return manufactOrderProdRepository.findAllByManufactOrderAndParentProductIsNotNull(manufactOrder);
    }

    // public void updateInfoProduct(Product product) {
    // productService.updateInfoProduct(product);
    // }
}
