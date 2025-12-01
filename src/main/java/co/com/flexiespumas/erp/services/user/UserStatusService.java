package co.com.flexiespumas.erp.services.user;

import co.com.flexiespumas.erp.entities.user.UserStatus;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.user.UserStatusRepository;
import co.com.flexiespumas.erp.request.utils.NameRequest;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class UserStatusService {

    @Autowired
    private UserStatusRepository userStatusRepository;

    public UserStatus findUserStatusByName(String name) {
        Optional<UserStatus> userStatus = userStatusRepository.findByNameEqualsIgnoreCase(name);
        if (userStatus.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR02", "NotFound exception",
                    Collections.singletonList("The Userstatus was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return userStatus.get();
    }

    public UserStatus findUserStatusById(Long userstatusId) {
        Optional<UserStatus> userStatus = userStatusRepository.findById(userstatusId);
        if (userStatus.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The Userstatus was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return userStatus.get();
    }

    public List<UserStatus> findAllUserStatus() {
        return userStatusRepository.findAll();
    }

    public UserStatus createUserStatus(NameRequest nameRequest) {
        Optional<UserStatus> optionalUserStatus = userStatusRepository
                .findByNameEqualsIgnoreCase(nameRequest.getName());

        if (!optionalUserStatus.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01UST01", "Request exception",
                    Collections.singletonList("The Userstatus already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        UserStatus userStatus = new UserStatus();
        userStatus.setName(nameRequest.getName());
        userStatusRepository.save(userStatus);
        return userStatus;
    }

    public UserStatus updateUserStatus(NameRequest updateNameRequest, Long userStatusId) {
        UserStatus userStatus = this.findUserStatusById(userStatusId);
        if (!userStatus.getName().equals(updateNameRequest.getName())) {
            Optional<UserStatus> optionalUserStatus = userStatusRepository
                    .findByNameEqualsIgnoreCase(updateNameRequest.getName());
            if (!optionalUserStatus.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01UST01", "Request exception",
                        Collections.singletonList("UserStatus " + updateNameRequest.getName() + " already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            userStatus.setName(updateNameRequest.getName());
            userStatusRepository.save(userStatus);
        }
        return userStatus;
    }

    public UserStatus deleteUserStatus(Long userStatusId) {
        UserStatus userStatus = this.findUserStatusById(userStatusId);
        userStatusRepository.delete(userStatus);
        return userStatus;
    }
}
