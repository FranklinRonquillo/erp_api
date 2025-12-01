package co.com.flexiespumas.erp.services.manufactorder;

import co.com.flexiespumas.erp.entities.orderformula.ManufactOrder;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderStatus;
import co.com.flexiespumas.erp.entities.orderformula.ManufactOrderTransition;
import co.com.flexiespumas.erp.repositories.manufactorder.ManufactOrderTransitionRepository;
import co.com.flexiespumas.erp.request.worker.ProcessMORequest;
import co.com.flexiespumas.erp.services.user.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ManufactOrderTransitionService {

    @Autowired
    private ManufactOrderTransitionRepository manufactOrderTransitionRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void generateTransition(ManufactOrder manufactOrder,
            ManufactOrderStatus previousMOStatus,
            String email,
            ProcessMORequest processMORequest) {

        ManufactOrderTransition manufactOrderTransition = new ManufactOrderTransition();
        manufactOrderTransition.setOriginStatus(previousMOStatus);
        manufactOrderTransition.setDestinationStatus(manufactOrder.getManufactOrderStatus());

        // if (processMORequest != null) {
        //     // Usuario que realiza la transición
        //     manufactOrderTransition.setUser(userService.findUserByEmailAndIsBackOffice(email));

        //     // Guardar descripción si la hay
        //     manufactOrderTransition.setDescription(processMORequest.getDescription());
        // } else {
        //     manufactOrderTransition.setUser(userService.findUserByEmailAndIsBackOffice(email));
        // }

        // Se elimina cualquier referencia a formulaStep
        manufactOrderTransition.setManufactOrder(manufactOrder);
        manufactOrderTransition.setCreatedAt(LocalDateTime.now());

        manufactOrderTransitionRepository.save(manufactOrderTransition);
    }

    public List<ManufactOrderTransition> findAllTransitionsByManufactOrder(ManufactOrder manufactOrder) {
        return manufactOrderTransitionRepository.findAllByManufactOrderOrderByCreatedAtAsc(manufactOrder);
    }

    public List<ManufactOrderTransition> findTop2TransitionsByManufactOrder(ManufactOrder manufactOrder) {
        // return
        // manufactOrderTransitionRepository.findTop2ByManufactOrderOrderByCreatedAtDesc(manufactOrder);
        return manufactOrderTransitionRepository.findTop1ByManufactOrderOrderByCreatedAtDesc(manufactOrder);
    }
}
