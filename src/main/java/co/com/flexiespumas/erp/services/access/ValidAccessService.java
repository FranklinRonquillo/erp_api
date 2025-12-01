package co.com.flexiespumas.erp.services.access;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

import co.com.flexiespumas.erp.entities.masterusers.MasterUser;
import co.com.flexiespumas.erp.entities.user.ExternalUser;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionEnum;
import co.com.flexiespumas.erp.enums.masterusers.MasterUserTypeEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.enums.utils.TokenAttributeEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.exceptions.UnauthorizedException;
import co.com.flexiespumas.erp.objects.utils.ModPermAuthObject;
import co.com.flexiespumas.erp.objects.utils.ValidUserToken;
import co.com.flexiespumas.erp.request.auths.AccessRequest;
import co.com.flexiespumas.erp.responses.auths.AccessResponse;
import co.com.flexiespumas.erp.responses.users.ModPermTypeResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.masterusers.MasterUserService;
import co.com.flexiespumas.erp.services.user.ExternalUserService;
import co.com.flexiespumas.erp.services.user.PermissionService;
import co.com.flexiespumas.erp.services.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ValidAccessService {

    private final MasterUserService masterUserService;
    /*
     * Environments
     * */
    @Value("${master.secret.encode.jwt}")
    private String secretEncodeJwt;
    @Value("${master.secret.hash.jwt}")
    private String secretEncondeHash;
    @Value("${master.secret.cipher.instance}")
    private String cipherInstance;

    /*
     * Services
     * */
    private final PermissionService permissionService;
    private final UserService userService;
    private final ExternalUserService externalUserService;

    public AccessResponse validAccessPermissionUser(HttpServletRequest accessToken, AccessRequest accessRequest) {

        String token = this.validateBearerIsEmpty(accessToken);

        /*Decodifica el hash que llega en la solicitud*/
        String info = this.decryptStringHash(accessRequest.getDataAccess());
        String module = this.decodeJwt(info, "module");
        String permission = this.decodeJwt(info, "permission");
        String email = this.decodeJwt(token, "email");

        List<ModPermTypeResponse> modulePermList = permissionService.fillModulesAndPermissionsByUser(userService.findUserByEmail(email));

        AccessResponse accessResponse = new AccessResponse();
        accessResponse.setAccessGranted(this.validAccessForModuleAndPermission(modulePermList, module, permission));
        return accessResponse;
    }

    public AccessResponse validAccessUser(HttpServletRequest request, String moduleName, String permission) {
        String authorization = request.getHeader(ServAttributes.AUTHORIZATION.getValue());
        if (authorization == null) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }
        String token = authorization.split(" ")[1];

        if (token.isEmpty()) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }
        String email = this.decodeJwt(token, TokenAttributeEnum.EMAIL.getValue());
        Long userTypeId = this.decodeLongJwt(token, TokenAttributeEnum.USER_TYPE_ID.getValue());

        ValidUserToken valid = new ValidUserToken(userTypeId, token);
        this.validateUser(valid, email);

        if (
                (moduleName != null && permission != null) &&
                        ((valid.getAuthorizationObject().getModules() == null ||
                                valid.getAuthorizationObject().getModules().isEmpty()) ||
                                !this.validAccessForModuleAndPermissionExt(valid.getAuthorizationObject().getModules(), moduleName, permission))
        ) {
            throw new UnauthorizedException(new ErrorResponse(ExceptionCodeEnum.S01GNRC13));
        }
        return new AccessResponse(true);
    }

    public boolean validAccessForModuleAndPermissionExt(List<ModPermAuthObject> modulePermList, String module, String permission) {
        if (modulePermList.isEmpty()) {
            return false;
        } else {
            for (ModPermAuthObject modPermType : modulePermList) {
                if (modPermType.getModuleName().equalsIgnoreCase(module) && modPermType.getPermissionsTypes().contains(permission)) {
                    return true;
                }
            }
        }
        return false;
    }

    public AccessResponse validExternalAccessUser(HttpServletRequest request) {
        String authorization = request.getHeader(ServAttributes.AUTHORIZATION.getValue());
        if (authorization == null) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }
        String token = authorization.split(" ")[1];

        if (token.isEmpty()) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }

        this.validateExternalUser(this.decodeJwt(token, "username"), token);
        return new AccessResponse(true);
    }

    /*Metodo para validar el usuario que llega en el token*/
    public void validateUser(ValidUserToken valid, String email) {
        boolean mobile = this.decodeBooleanJwt(valid.getToken(), TokenAttributeEnum.MOBILE.getValue());
        valid.setMobile(mobile);
        String validToken;
        try {
            if (valid.getUserTypeId().equals(MasterUserTypeEnum.COLLABORATOR.getMasterUserTypeId())) {
                Users user = userService.findUserByEmail(email);
                validToken = mobile ? user.getMobileToken() : user.getToken();
                valid.setUser(user);
                valid.setAuthorizationObject(userService.findAuthObjectProfileByUser(user));
                valid.setSuperAdmin(user.isSuperadmin());
            } else {
                MasterUser masterUser = masterUserService.findMasterUserByEmailAndUserType(email, valid.getUserTypeId());
                validToken = mobile ? masterUser.getMobileToken() : masterUser.getToken();
                valid.setMasterUser(masterUser);
                valid.setAuthorizationObject(masterUser.getAuthorizationObject());
                valid.setSuperAdmin(masterUser.isSuperadmin());
            }

        } catch (BadRequestException | NotFoundException e) {
            throw new ForbiddenException(new ErrorResponse(ExceptionCodeEnum.S01GNRC10));
        }

        if (validToken == null) {
            throw new ForbiddenException(new ErrorResponse(ExceptionCodeEnum.S01GNRC11));
        }
        if (!valid.getToken().equals(validToken)) {
            throw new ForbiddenException(new ErrorResponse(ExceptionCodeEnum.S01GNRC12));
        }
    }

    /*Metodo para validar el usuario que llega en el token*/
    public boolean validateExternalUser(String username, String token) {
        ExternalUser extUser;
        try {
            extUser = externalUserService.findByUsername(username);
        } catch (BadRequestException | NotFoundException e) {
            throw new ForbiddenException(new ErrorResponse(ExceptionCodeEnum.S01GNRC10));
        }

        if (!token.equals(extUser.getToken())) {
            throw new ForbiddenException(new ErrorResponse(ExceptionCodeEnum.S01GNRC12));
        }
        return true;
    }

    public boolean validAccessForModuleAndPermission(List<ModPermTypeResponse> modulePermList, String module, String permission) {
        if (modulePermList.isEmpty()) {
            return false;
        } else {
            for (ModPermTypeResponse modPermType : modulePermList) {
                if (modPermType.getModuleName().equalsIgnoreCase(module) && modPermType.getPermissionsTypes().contains(permission)) {
                    return true;
                }
            }
        }
        return false;
    }


    /*Metodo para desencriptar el token obteniendo el valor parametrizado*/
    public String decodeJwt(String token, String value) {
        String tokenDecoded;
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretEncodeJwt);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            Map<String, Claim> claims = jwt.getClaims();
            tokenDecoded = claims.get(value).asString();
        } catch (JWTDecodeException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.SECURITY_EXCEPTION.getCode(), ExceptionEnum.SECURITY_EXCEPTION.getValue(),
                    Collections.singletonList(e.getMessage()));
            throw new ForbiddenException(new ErrorResponse(errors));
        } catch (SignatureVerificationException e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC14);
        } catch (TokenExpiredException e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC15);
        } catch (Exception e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC16);
        }
        return tokenDecoded;
    }

    // Decodificar el hash para obtener el email encriptado
    public String decryptStringHash(String encryptData) {
        try {
            SecretKeySpec secretKeySpec = this.createStringKey();

            Cipher cipher = Cipher.getInstance(cipherInstance);
            cipher.init(Cipher.DECRYPT_MODE, secretKeySpec);

            byte[] encryptBytes = Base64.getDecoder().decode(encryptData);
            byte[] decryptData = cipher.doFinal(encryptBytes);
            return new String(decryptData);
        } catch (Exception e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC14);
        }
    }

    // Codificar email para obtener un hash
    public String encryptStringHash(String data) {
        try {
            SecretKeySpec secretKeySpec = this.createStringKey();

            Cipher cipher = Cipher.getInstance(cipherInstance);
            cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);

            byte[] encryptData = data.getBytes(StandardCharsets.UTF_8);
            byte[] encryptBytes = cipher.doFinal(encryptData);
            return Base64.getEncoder().encodeToString(encryptBytes);

        } catch (Exception e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC14);
        }
    }

    // Crear clave de codificacion del hash
    public SecretKeySpec createStringKey() {
        try {
            byte[] encryptationKey = secretEncondeHash.getBytes(StandardCharsets.UTF_8);
            MessageDigest sha = MessageDigest.getInstance("SHA-1");
            encryptationKey = sha.digest(encryptationKey);
            encryptationKey = Arrays.copyOf(encryptationKey, 16);
            return new SecretKeySpec(encryptationKey, "AES");
        } catch (Exception e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC14);
        }
    }

    /*Validar si el acces token que llega se encuentra vacio*/
    public String validateBearerIsEmpty(HttpServletRequest tokenRequest) {
        String authorization = tokenRequest.getHeader(ServAttributes.AUTHORIZATION.getValue());
        if (authorization == null || authorization.isEmpty()) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC09);
        }
        return authorization.split(" ")[1];
    }

    public List<ModPermTypeResponse> findModulesPermissionsByUser(Users user) {
        return permissionService.fillModulesAndPermissionsByUser(user);
    }

    public List<ModPermTypeResponse> findModulesPermissionsByUserIdAndUserTypeId(Long userId, Long userTypeId) {
        return permissionService.fillModulesAndPermissionsByUserIdAndUserTypeId(userId, userTypeId);
    }

    public boolean decodeBooleanJwt(String token, String value) {
        boolean tokenDecoded;
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretEncodeJwt);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            Map<String, Claim> claims = jwt.getClaims();
            tokenDecoded = claims.get(value).asBoolean();
        } catch (JWTDecodeException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.SECURITY_EXCEPTION.getCode(), ExceptionEnum.SECURITY_EXCEPTION.getValue(),
                    Collections.singletonList(e.getMessage()));
            throw new ForbiddenException(new ErrorResponse(errors));
        } catch (SignatureVerificationException e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC14);
        } catch (TokenExpiredException e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC15);
        } catch (Exception e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC16);
        }
        return tokenDecoded;
    }

    public Long decodeLongJwt(String token, String value) {
        Long tokenDecoded;
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretEncodeJwt);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            Map<String, Claim> claims = jwt.getClaims();
            tokenDecoded = claims.get(value).asLong();
        } catch (JWTDecodeException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.SECURITY_EXCEPTION.getCode(), ExceptionEnum.SECURITY_EXCEPTION.getValue(),
                    Collections.singletonList(e.getMessage()));
            throw new ForbiddenException(new ErrorResponse(errors));
        } catch (SignatureVerificationException e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC14);
        } catch (TokenExpiredException e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC15);
        } catch (Exception e) {
            throw new ForbiddenException(ExceptionCodeEnum.S01GNRC16);
        }
        return tokenDecoded;
    }

    public String generateScheduledAccessTokenWithUser(Users users) {
        Algorithm algorithm = Algorithm.HMAC256(secretEncodeJwt);

        /*Fecha de expiracion para el token*/
        Calendar dateExpiration = Calendar.getInstance();
        dateExpiration.add(Calendar.DAY_OF_MONTH, 1);

        /*Generacion del token*/
        return "Bearer " + JWT.create().withExpiresAt(dateExpiration.getTime())
                .withClaim("scheduled", true)
                .withClaim("userId", users.getId())
                .sign(algorithm);
    }
}
