package co.com.flexiespumas.erp.services.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.entities.user.UserPhone;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.repositories.user.UserPhoneRepository;
import co.com.flexiespumas.erp.request.auths.DeviceInfoRequest;
import co.com.flexiespumas.erp.request.auths.LoginRequest;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserPhoneService {

    private final UserPhoneRepository userPhoneRepository;


    public UserPhone findUserPhoneByUserAndImei(Users user, String imei) {
        Optional<UserPhone> optional = userPhoneRepository.findByUserAndImei(user, imei);
        if (optional.isEmpty()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP01);
        }
        return optional.get();
    }

    public void validImeiAccess(Users user, String imei) {
        UserPhone userPhone = this.findUserPhoneByUserAndImei(user, imei);
        if (!userPhone.isActive()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP12);
        }
    }

    /* enrollment is disabled
    @Transactional
    public void validAndAddImeiAccess(Users user, String imei) {
        if (!userPhoneRepository.existsByUserAndImeiAndIsActiveTrue(user, imei)) {
            if (userPhoneRepository.existsByImeiAndIsActiveTrue(imei)) {
                throw new BadRequestException(ExceptionCodeEnum.C01USRP09);
            } else if (userPhoneRepository.existsByImeiAndInactiveDateIsAfter(imei, LocalDateTime.now().minusMonths(1))) {
                throw new BadRequestException(ExceptionCodeEnum.C01USRP10);
            } else {
                if ((userPhoneRepository.countByUser(user)) >= 3) {
                    throw new BadRequestException(ExceptionCodeEnum.C01USRP11);
                }
                userPhoneRepository.inactiveUserPhonesUser(user, LocalDateTime.now());
                UserPhone userPhone = new UserPhone();
                userPhone.setUser(user);
                userPhone.setImei(imei);
                userPhone.setActive(true);
                userPhone.setActiveDate(LocalDateTime.now());
                userPhoneRepository.save(userPhone);
            }
        }
    }
     */

    @Transactional
    public void validAndAddImeiAccessTemporary(Users user, LoginRequest loginRequest) {
        if (this.userPhoneRepository.existsByUserAndImeiAndIsActiveTrue(user, loginRequest.getImei())) return;
        this.userPhoneRepository.inactiveUserPhonesUser(user, LocalDateTime.now());
        this.userPhoneRepository.inactiveUserPhonesByImei(loginRequest.getImei(), LocalDateTime.now());
        UserPhone userPhone = new UserPhone();
        userPhone.setUser(user);
        userPhone.setImei(loginRequest.getImei());
        userPhone.setActive(true);
        userPhone.setActiveDate(LocalDateTime.now());
        this.setDeviceInfo(userPhone, loginRequest.getDeviceInfo());
        this.userPhoneRepository.save(userPhone);
    }

    protected void setDeviceInfo(UserPhone userPhone, DeviceInfoRequest deviceInfo) {
        if (deviceInfo == null) return;
        userPhone.setDeviceName(deviceInfo.getDeviceName());
        userPhone.setModel(deviceInfo.getModel());
        userPhone.setBrand(deviceInfo.getBrand());
        userPhone.setDeviceYear(deviceInfo.getDeviceYear());
        userPhone.setDeviceType(deviceInfo.getDeviceType());
        userPhone.setOsName(deviceInfo.getOsName());
        userPhone.setOsVersion(deviceInfo.getOsVersion());
    }

    public UserPhone findUserPhoneByImei(String imei) {
        Optional<UserPhone> optional = userPhoneRepository.findByImeiAndIsActiveTrue(imei);
        if (optional.isEmpty()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP01);
        }

        if (!optional.get().isActive()) {
            throw new BadRequestException(ExceptionCodeEnum.C01USRP02);
        }

        return optional.get();
    }

    @Transactional
    public void updateInfoUserPhone(UserPhone userPhone) {
        userPhoneRepository.save(userPhone);
    }


}
