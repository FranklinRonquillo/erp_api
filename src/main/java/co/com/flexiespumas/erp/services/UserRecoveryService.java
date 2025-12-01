package co.com.flexiespumas.erp.services;

import co.com.flexiespumas.erp.entities.UserRecovery;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.UserRecoveryRepository;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;

@Service
@Slf4j
public class UserRecoveryService {

    @Autowired
    UserRecoveryRepository userRecoveryRepository;

    @Value("${spring.service.change.pass.url.bo}")
    String changePassUrlBackOffice;

    @Value("${spring.service.change.pass.url.wo}")
    String changePassUrlWorker;


    @Autowired
    UtilService utilService;

    public String createPasswordRecovery(String email, String platform) {
        Optional<UserRecovery> userRecovery = userRecoveryRepository.findByEmailIgnoreCase(email);

        String token = utilService.generateTokenRecovery(email);

        String subject = "ChangePassword";

        String url = changePassUrlBackOffice + "/" + token;
        if (platform.equalsIgnoreCase("Workers")) {
            url = changePassUrlWorker + "/" + token;
        }

        String message = "A password change request has been sent \n " +
                "Ingresa al link para continuar: " + url + " El token expira en 24 horas.";

        if (userRecovery.isEmpty()) {
            UserRecovery createPassRecovery = new UserRecovery();
            createPassRecovery.setEmail(email);
            createPassRecovery.setExpirationDate(LocalDateTime.now().plusDays(1));
            createPassRecovery.setToken(token);
            userRecoveryRepository.save(createPassRecovery);
        } else {
//            if (LocalDateTime.now().isAfter(userRecovery.get().getExpirationDate())){
            userRecovery.get().setExpirationDate(LocalDateTime.now().plusDays(1));
            userRecovery.get().setToken(token);
            userRecoveryRepository.save(userRecovery.get());
//            }
        }
        utilService.sendTemplate(email, subject, message);
        String response = "A password change request has been sent to the email: " + email + " \nVerify your email account to continue";

        return response;
    }

    public boolean validatePasswordRecovery(String token) {
        String email = utilService.decodeEmailJwt(token);
        Optional<UserRecovery> userRecovery = userRecoveryRepository.findByEmailIgnoreCase(email);

        boolean validation = true;

        if (userRecovery.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                    Collections.singletonList("A password change request has not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        if (LocalDateTime.now().isAfter(userRecovery.get().getExpirationDate())) {
            ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                    Collections.singletonList("The password change request has expired, please request a new one"));
            throw new BadRequestException(new ErrorResponse(errors));
        } else {
            if (!token.equals(userRecovery.get().getToken())) {
                ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                        Collections.singletonList("Invalid token"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
        }

        return validation;
    }

    public boolean validateActiveTokenRecovery(String token) {
        String email = utilService.decodeEmailJwt(token);
        Optional<UserRecovery> userRecovery = userRecoveryRepository.findByEmailIgnoreCase(email);

        boolean validation = true;

        if (userRecovery.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                    Collections.singletonList("A password change request has not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        if (LocalDateTime.now().isAfter(userRecovery.get().getExpirationDate())) {
            return false;
        } else {
            if (!token.equals(userRecovery.get().getToken())) {
                ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                        Collections.singletonList("Invalid token"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
        }

        return validation;
    }

    public void deletePasswordRecoveryByEmail(String email) {
        userRecoveryRepository.deletePasswordRecoveryByEmail(email);
    }

    @Transactional
    public void updateUserRecovery(UserRecovery userRecovery) {

        Optional<UserRecovery> recovery = userRecoveryRepository.findByEmailIgnoreCase(userRecovery.getEmail());
        if (!recovery.isEmpty()){
            recovery.get().setToken(userRecovery.getToken());
            recovery.get().setExpirationDate(userRecovery.getExpirationDate());
            userRecoveryRepository.save(recovery.get());
        }else {
            userRecoveryRepository.save(userRecovery);
        }
    }

}
