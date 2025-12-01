package co.com.flexiespumas.erp.services.user;

import co.com.flexiespumas.erp.entities.user.PersonalIdType;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.user.PersonalIdTypeRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PersonalIdTypeService {

    @Autowired
    private PersonalIdTypeRepository personalIdTypeRepository;

    public PersonalIdType findPersonalIdTypeByName(String name){
        Optional<PersonalIdType> typeId = personalIdTypeRepository.findByNameEqualsIgnoreCase(name);
        if (typeId.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR02", "NotFound Exception",
                    Collections.singletonList("PersonalIdType was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return typeId.get();
    }

    public PersonalIdType findPersonalIdTypeById(Long userstatusId){
        Optional<PersonalIdType> typeId = personalIdTypeRepository.findById(userstatusId);
        if (typeId.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound Exception",
                    Collections.singletonList("PersonalIdType was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return typeId.get();
    }

    public List<PersonalIdType> findAllPersonalIdTypes(){
        return personalIdTypeRepository.findAll();
    }

    public PersonalIdType createPersonalIdType(NameRequest nameRequest) {
        Optional<PersonalIdType> optional = personalIdTypeRepository.findByNameEqualsIgnoreCase(nameRequest.getName());
        if (!optional.isEmpty()){
            ErrorDetailResponse errors = new ErrorDetailResponse("C01PIT01", "Request Exception",
                    Collections.singletonList("PersonalIdType "+nameRequest.getName()+" already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        PersonalIdType personalIdType = new PersonalIdType();
        personalIdType.setName(nameRequest.getName());
        personalIdTypeRepository.save(personalIdType);
        return personalIdType;
    }


    public PersonalIdType updatePersonalIdType(NameRequest updateNameRequest, Long personalIdTypeId) {
        PersonalIdType personalIdType = this.findPersonalIdTypeById(personalIdTypeId);
        if (!personalIdType.getName().equals(updateNameRequest.getName())){
            Optional<PersonalIdType> optional = personalIdTypeRepository.findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!optional.isEmpty()){
                ErrorDetailResponse errors = new ErrorDetailResponse("C01PIT01", "Request Exception",
                        Collections.singletonList("The PersonalIdType "+updateNameRequest.getName()+" already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            personalIdType.setName(updateNameRequest.getName());
            personalIdTypeRepository.save(personalIdType);
        }
        return personalIdType;
    }
}
