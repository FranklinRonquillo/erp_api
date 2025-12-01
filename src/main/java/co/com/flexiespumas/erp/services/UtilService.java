package co.com.flexiespumas.erp.services;

import co.com.flexiespumas.erp.entities.user.ExternalUser;
import co.com.flexiespumas.erp.entities.user.Permission;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.exceptions.ExceptionEnum;
import co.com.flexiespumas.erp.enums.exceptions.OtherExceptionEnum;
import co.com.flexiespumas.erp.enums.utils.DateFormatEnum;
import co.com.flexiespumas.erp.enums.utils.FieldTypeEnum;
import co.com.flexiespumas.erp.enums.utils.TokenAttributeEnum;
import co.com.flexiespumas.erp.enums.utils.ValidUserUatEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.objects.DateUtil;
import co.com.flexiespumas.erp.objects.FormulaImage;
import co.com.flexiespumas.erp.objects.utils.BasicTokenInfo;
import co.com.flexiespumas.erp.request.utils.FilterRequest;
import co.com.flexiespumas.erp.responses.auths.ExtLoginResponse;
import co.com.flexiespumas.erp.responses.auths.LoginResponse;
import co.com.flexiespumas.erp.responses.users.ModulePermissionResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.services.access.ValidAccessService;
import co.com.flexiespumas.erp.services.user.PermissionService;
import co.com.flexiespumas.erp.vms3.Asset;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.util.IOUtils;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@RequiredArgsConstructor
public class UtilService {

    private static final Logger log = LoggerFactory.getLogger(UtilService.class);

    @Value("${erp.secret.jwt}")
    private String erpSecretJwt;

    @Autowired
    PermissionService permissionService;

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${cloud.aws.bucket.name}")
    private String BUCKET;

    @Value("${email.params.from}")
    private String sender;

    public String encodePassword(String password) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(password);
    }

    public String loginToken(Users user) {

        String token = null;

        try {
            Algorithm algorithm = Algorithm.HMAC256(erpSecretJwt);
            Calendar dateExpiration = Calendar.getInstance();
            dateExpiration.add(Calendar.DAY_OF_MONTH, 1);

            token = JWT.create().withExpiresAt(dateExpiration.getTime())
                    .withClaim("email", user.getEmail())
                    .sign(algorithm);
        } catch (JWTCreationException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                    Collections.singletonList(e.getMessage()));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        return token;
    }

    public List<Permission> findPermissionsByUser(String email) {
        return permissionService.findPermissionsByUser(email);
    }

    public void fillPermissionTypes(ModulePermissionResponse modulePermissionResponse, String permissionType) {
        if (permissionType.equals("read"))
            modulePermissionResponse.getTypes().setRead(true);
        if (permissionType.equals("write"))
            modulePermissionResponse.getTypes().setWrite(true);
        if (permissionType.equals("delete"))
            modulePermissionResponse.getTypes().setDelete(true);
    }

    public String generateTokenRecovery(String email) {
        String token = null;
        Calendar dateExpiration = Calendar.getInstance();
        dateExpiration.add(Calendar.DAY_OF_MONTH, 1);
        try {
            Algorithm algorithm = Algorithm.HMAC256(erpSecretJwt);
            token = JWT.create().withExpiresAt(dateExpiration.getTime())
                    .withClaim("email", email)
                    .sign(algorithm);
        } catch (JWTCreationException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse("J01", "Request exception",
                    Collections.singletonList(e.getMessage()));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        return token;
    }

    public void sendTemplate(String to, String subject, String message) {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");
            to = to.toLowerCase();
            helper.setFrom(sender);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(message, true);
            javaMailSender.send(mimeMessage);
        } catch (MessagingException e) {
            log.error("Hubo un error al intentar enviar un correo: {} - error: {}", to, e.getMessage());
        }
    }

    @Value("${cloud.aws.region.static}")
    private String region;

    @Transactional
    public String saveFileS3(MultipartFile multipartFile) {
        AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                .withRegion(region)
                .build();

        String extension = StringUtils.getFilenameExtension(multipartFile.getOriginalFilename());
        String key = String.format("%s.%s", UUID.randomUUID(), extension);

        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(multipartFile.getContentType());

        try {
            PutObjectRequest putObjectRequest = new PutObjectRequest(
                    BUCKET,
                    key,
                    multipartFile.getInputStream(),
                    objectMetadata);

            s3Client.putObject(putObjectRequest);
            return key;

        } catch (IOException e) {
            e.printStackTrace();
            ErrorDetailResponse errors = new ErrorDetailResponse(
                    "A01",
                    "S3 Exception",
                    Collections.singletonList("File could not be saved"));
            throw new ForbiddenException(new ErrorResponse(errors));
        }
    }

    public Asset getFileS3(String key) {
        AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                .withRegion(region)
                .build();

        S3Object s3Object = s3Client.getObject(BUCKET, key);
        ObjectMetadata metadata = s3Object.getObjectMetadata();
        Asset asset = new Asset();

        try {
            S3ObjectInputStream inputStream = s3Object.getObjectContent();
            byte[] bytes = IOUtils.toByteArray(inputStream);

            asset.setContent(bytes);
            asset.setContentType(metadata.getContentType());

        } catch (IOException e) {
            e.printStackTrace();
            ErrorDetailResponse errors = new ErrorDetailResponse(
                    "A01",
                    "S3 Exception",
                    Collections.singletonList("File not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }

        return asset;
    }

    @Transactional
    public void deleteFileS3(String key) {
        AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                .withRegion(region)
                .build();

        try {
            s3Client.deleteObject(BUCKET, key);
        } catch (Exception e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(
                    "A01",
                    "S3 Exception",
                    Collections.singletonList(e.getMessage()));
            throw new ForbiddenException(new ErrorResponse(errors));
        }
    }

    public String getUrlFileS3(String key) {
        return String.format("https://%s.s3.amazonaws.com/%s", BUCKET, key);
    }

    public List<FormulaImage> saveImages(MultipartFile[] formulaImagesRequest) {
        List<FormulaImage> responseImagesList = new ArrayList<>();
        if (formulaImagesRequest != null) {
            for (MultipartFile multipartFile : formulaImagesRequest) {
                FormulaImage image = new FormulaImage();
                String imageKey = this.saveFileS3(multipartFile);
                image.setImageName(multipartFile.getOriginalFilename());
                image.setImageKey(imageKey);
                image.setImageUrl(this.getUrlFileS3(imageKey));
                responseImagesList.add(image);
            }
        }
        return responseImagesList;
    }

    public String deleteImages(String imageKey) {
        this.deleteFileS3(imageKey);
        return "The image was successfully deleted";
    }

    public DateUtil getDatesFromString(String date) {
        DateUtil dateUtil = new DateUtil();

        if (date != null) {
            String[] transDate = date.split("-");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            if (transDate[0].equalsIgnoreCase("null") || transDate[0].isEmpty()) {
                dateUtil.setInitDate(LocalDate.now().minusYears(4));
            } else {
                dateUtil.setInitDate(LocalDate.parse(transDate[0], formatter).atStartOfDay().toLocalDate());
            }
            if (transDate[1].equalsIgnoreCase("null") || transDate[1].isEmpty()) {
                dateUtil.setEndDate(LocalDate.now().plusDays(1));
            } else {
                dateUtil.setEndDate(LocalDate.parse(transDate[1], formatter).atStartOfDay().toLocalDate().plusDays(1));
            }
        } else {
            dateUtil.setInitDate(LocalDate.now().minusYears(4));
            dateUtil.setEndDate(LocalDate.now().plusDays(1));
        }

        return dateUtil;
    }

    // Métodos de reemplazo de nombres de columnas y ordenamiento
    public String replaceColumNameForProductTable(String columName) {
        switch (columName) {
            case "pst":
                return "product_status_id";
            case "sk":
                return "sku";
            case "prn":
                return "name";
            case "brd":
                return "brand_id";
            case "measurementUnits":
                return "measurement_unit_id";
            case "inventory":
                return "quantity";
            default:
                return "id";
        }
    }

    public Sort replaceDirectionSort(String tableName, String order) {
        return order.equalsIgnoreCase("DESC") ? Sort.by(tableName).descending() : Sort.by(tableName).ascending();
    }

    public String replaceColumNameforUserProductTable(String request) {
        switch (request) {
            case "ust":
                return "user_status_id";
            case "usn":
                return "full_name";
            case "document":
                return "personal_id_type";
            case "rid":
                return "role_id";
            case "email":
                return "email";
            case "phone":
                return "phone";
            default:
                return "id";
        }
    }

    public String replaceColumNameForTransactionTable(String request) {
        switch (request) {
            case "trst":
                return "transaction_status_id";
            case "tty":
                return "transaction_type_id";
            case "supCus":
                return "provider_id, client_id";
            case "quantity":
                return "quantity";
            case "unitAmount":
                return "amount";
            case "dtt":
                return "create_at";
            case "lot":
                return "batch_id";
            default:
                return "id";
        }
    }

    public String replaceColumnNameForFormulaTable(String request) {
        switch (request) {
            case "state":
                return "formula_status_id";
            case "nameFormula":
                return "name";
            default:
                return "id";
        }
    }

    public String replaceColumnNameForCutFormulaTable(String request) {
        switch (request) {
            case "cfst":
                return "formula_status_id";
            case "frn":
                return "name";
            default:
                return "id";
        }
    }

    public String replaceColumnNameForManufactOrderTable(String request) {
        switch (request) {
            case "ust":
                return "manufacture_order_status_id";
            case "dateCreation":
                return "created_at";
            case "dateExecuted":
                return "executed_at";
            case "orderType":
                return "manufacture_order_type_id";
            case "scheduledAt":
                return "mos.starts_at";
            default:
                return "id";
        }
    }

    //
    //
    //
    //
    //
    /*
     * Environments
     */
    @Value("${master.secret.encode.jwt}")
    private String secretEncodeJwt;

    @Value("${spring.application.env}")
    private String environment;
    
    @Value("${master.secret.hash.jwt}")
    private String secretEncondeHash;
    
    @Value("${master.secret.cipher.instance}")
    private String cipherInstance;

    /*
     * Values
     */
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final DecimalFormatSymbols US_SYMBOLS = new DecimalFormatSymbols(Locale.US);

    /*
     * Services
     */
    private final EntityManager entityManager;

    /* Metodo utilizado para generar el nuevo token despues del inicio de sesion */
    public LoginResponse loginToken(BasicTokenInfo basicTokenInfo) {

        LoginResponse loginResponse = new LoginResponse();

        try {
            Algorithm algorithm = Algorithm.HMAC256(secretEncodeJwt);

            /* Fecha de expiracion para el token */
            Calendar dateExpiration = Calendar.getInstance();

            /* Fecha de expiracion para el token de refresco */
            Calendar expirationRefresh;
            if (basicTokenInfo.isMobileAccess()) {
                dateExpiration.add(Calendar.DAY_OF_MONTH, 7);
                expirationRefresh = (Calendar) dateExpiration.clone();
                expirationRefresh.add(Calendar.DAY_OF_MONTH, 7);
            } else {
                dateExpiration.add(Calendar.DAY_OF_MONTH, 1);
                expirationRefresh = (Calendar) dateExpiration.clone();
                expirationRefresh.add(Calendar.DAY_OF_MONTH, 1);
            }

            /* Generacion del token */
            loginResponse.setToken(JWT.create().withExpiresAt(dateExpiration.getTime())
                    .withClaim(TokenAttributeEnum.EMAIL.getValue(), basicTokenInfo.getEmail())
                    .withClaim(TokenAttributeEnum.USER_ID.getValue(), basicTokenInfo.getUserId())
                    .withClaim(TokenAttributeEnum.ROLE_ID.getValue(), basicTokenInfo.getRoleId())
                    .withClaim(TokenAttributeEnum.USERNAME_CODE.getValue(), basicTokenInfo.getUsernameCode())
                    .withClaim(TokenAttributeEnum.PROFILE_ID.getValue(), basicTokenInfo.getProfileId())
                    .withClaim(TokenAttributeEnum.MOBILE.getValue(), basicTokenInfo.isMobileAccess())
                    .withClaim(TokenAttributeEnum.USER_TYPE_ID.getValue(), basicTokenInfo.getUserTypeId())
                    .sign(algorithm));

            /* Tiempo restante del token */
            loginResponse.setTokenExpires(dateExpiration.getTimeInMillis());

            /* Generacion del token de refresco */
            loginResponse.setRefreshToken(JWT.create().withExpiresAt(expirationRefresh.getTime())
                    .withClaim(TokenAttributeEnum.VALID.getValue(),
                            encryptStringHash(basicTokenInfo.getEmail()))
                    .withClaim(TokenAttributeEnum.USER_TYPE_ID.getValue(),
                            encryptStringHash(basicTokenInfo.getUserTypeId().toString()))
                    .sign(algorithm));

            /* Tiempo restante del token de expiracion */
            loginResponse.setRefreshTokenExpires(
                    ((expirationRefresh.getTimeInMillis() - dateExpiration.getTimeInMillis()) / 1000));
            loginResponse.setAcceptedTerms(basicTokenInfo.getAcceptedTerms());
            loginResponse.setFinishedLocalization(basicTokenInfo.getFinishedLocalization());
        } catch (JWTCreationException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.JWT_EXCEPTION.getCode(),
                    ExceptionEnum.REQUEST_EXCEPTION.getValue(),
                    Collections.singletonList(e.getMessage()));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        loginResponse.setUser(basicTokenInfo.getFullName());
        loginResponse.setUsernameCode(basicTokenInfo.getUsernameCode());
        loginResponse.setStore(basicTokenInfo.getStoreInfo());
        loginResponse.setUserTypeId(basicTokenInfo.getUserTypeId());

        return loginResponse;
    }

    public ExtLoginResponse externalLoginToken(ExternalUser externalUser) {

        ExtLoginResponse loginResponse = new ExtLoginResponse();

        try {
            Algorithm algorithm = Algorithm.HMAC256(secretEncodeJwt);

            /* Fecha de expiracion para el token */
            Calendar dateExpiration = Calendar.getInstance();

            /* Fecha de expiracion para el token de refresco */
            Calendar expirationRefresh;
            dateExpiration.add(Calendar.DAY_OF_MONTH, 1);
            expirationRefresh = (Calendar) dateExpiration.clone();
            expirationRefresh.add(Calendar.DAY_OF_MONTH, 1);

            /* Generacion del token */
            loginResponse.setToken(JWT.create().withExpiresAt(dateExpiration.getTime())
                    .withClaim("username", externalUser.getUsername())
                    .withClaim("userId", externalUser.getId())
                    .sign(algorithm));

            /* Tiempo restante del token */
            loginResponse.setTokenExpires(dateExpiration.getTimeInMillis());

            /* Generacion del token de refresco */
            loginResponse.setRefreshToken(JWT.create().withExpiresAt(expirationRefresh.getTime())
                    .withClaim("valid", encryptStringHash(externalUser.getUsername()))
                    .sign(algorithm));

            /* Tiempo restante del token de expiracion */
            loginResponse.setRefreshTokenExpires(
                    ((expirationRefresh.getTimeInMillis() - dateExpiration.getTimeInMillis()) / 1000));
        } catch (JWTCreationException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(ExceptionEnum.JWT_EXCEPTION.getCode(),
                    ExceptionEnum.REQUEST_EXCEPTION.getValue(),
                    Collections.singletonList(e.getMessage()));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        loginResponse.setUser(externalUser.getName());
        loginResponse.setUsernameCode(externalUser.getUsername());
        return loginResponse;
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

    /* Metodo utilizado para desencriptar el token obtener el email */
    public String decodeEmailJwt(String token) {
        return decodeJwt(token, TokenAttributeEnum.EMAIL.getValue());
    }

    /* Metodo utilizado para desencriptar el token obtener el userType */
    public Long decodeUserTypeJwt(String token) {
        return decodeLongJwt(token, TokenAttributeEnum.USER_TYPE_ID.getValue());
    }

    /* Metodo utilizado para desencriptar el token obtener el userId */
    public Long decodeUserIdJwt(String token) {
        return decodeLongJwt(token, TokenAttributeEnum.USER_ID.getValue());
    }

    /* Metodo utilizado para desencriptar el token obtener el email */
    public String decodeUsernameJwt(String token) {
        return decodeJwt(token, TokenAttributeEnum.USERNAME_CODE.getValue());
    }

    /*
     * Metodo utilizado para desencriptar el token que llega de la validacion del
     * token de refresco
     */
    public String decodeRefreshValidJwt(String token) {
        return decodeJwt(token, TokenAttributeEnum.VALID.getValue());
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

    public String generateAccessCode() {
        return String.valueOf(ThreadLocalRandom.current().nextInt(100000, 999999));
    }

    public Pageable createPageAndSort(FilterRequest filterRequest) {
        filterRequest.setPage((filterRequest.getPage()) > 0 ? filterRequest.getPage() - 1 : filterRequest.getPage());
        Pageable pageable;
        if (filterRequest.getColumn() == null || filterRequest.getColumn().isEmpty()) {
            pageable = PageRequest.of(filterRequest.getPage(), filterRequest.getSize());
        } else {
            pageable = PageRequest.of(filterRequest.getPage(), filterRequest.getSize(),
                    this.createSort(filterRequest.getOrder(), filterRequest.getColumn()));
        }
        return pageable;
    }

    public Pageable createPageAndSort(
            FilterRequest filterRequest,
            String column2) {

        filterRequest.setPage(
                (filterRequest.getPage()) > 0 ? filterRequest.getPage() - 1 : filterRequest.getPage());

        Pageable pageable;

        if (filterRequest.getColumn() == null ||
                filterRequest.getColumn().isEmpty()) {

            pageable = PageRequest.of(filterRequest.getPage(), filterRequest.getSize());
        } else {

            pageable = PageRequest.of(filterRequest.getPage(), filterRequest.getSize(),
                    this.createSort(filterRequest.getOrder(), filterRequest.getColumn(), column2));
        }
        return pageable;
    }

    public Sort createSort(
            String order,
            String column,
            String column2) {

        if ("desc".equalsIgnoreCase(order)) {

            return Sort.by(Sort.Direction.DESC, column)
                    .and(Sort.by(Sort.Direction.DESC, column2));
        } else {

            return Sort.by(Sort.Direction.ASC, column)
                    .and(Sort.by(Sort.Direction.DESC, column2));
        }
    }

    public Sort createSort(String order, String column) {
        if ("desc".equalsIgnoreCase(order)) {
            return Sort.by(Sort.Direction.DESC, column);
        } else {
            return Sort.by(Sort.Direction.ASC, column);
        }
    }

    public void validMinTreeChar(String value) {
        if (value.length() < 3) {
            throw new BadRequestException(OtherExceptionEnum.MIN_CHAR_3);
        }
    }

    public String normalizeStringSpaces(String input) {
        return input.trim().replaceAll("\\s+", " ");
    }

    public JsonNode stringToJson(String jsonString) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readTree(jsonString);
        } catch (IOException e) {
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }

    public boolean validParseDate(String value, ExceptionCodeEnum exceptionCodeEnum) {
        try {
            DateTimeFormatter formatters = DateTimeFormatter.ofPattern(DateFormatEnum.DD_MM_YYYY.getValue());
            LocalDate.parse(value, formatters);
            return true;
        } catch (Exception e) {
            throw new BadRequestException(exceptionCodeEnum);
        }
    }

    public void validParseBoolean(String value, ExceptionCodeEnum exceptionCodeEnum) {
        if (!"true".equalsIgnoreCase(value) && !"false".equalsIgnoreCase(value)) {
            throw new BadRequestException(exceptionCodeEnum);
        }
    }

    public void validFieldType(Long fieldTypeId, String value) {

        if (fieldTypeId.equals(FieldTypeEnum.DATE.getFieldTypeId())) {
            this.validParseDate(value, ExceptionCodeEnum.C01OFLD42);
        }
        if (fieldTypeId.equals(FieldTypeEnum.BINARY.getFieldTypeId())) {
            this.validParseBoolean(value, ExceptionCodeEnum.C01OFLD43);
        }
    }

    public String objectToString(Object object) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(object);
        } catch (IOException e) {
            throw new BadRequestException(ExceptionCodeEnum.C01STTP01);
        }
    }

    // Revisar metodo
    public String replaceColumnNameForParametrizedOrderTable(String request, String entity) {
        return switch (request) {
            case "createdAt" -> this.replaceColumnNameCreatedAtForParametrizedOrderTable(entity);
            case "status" -> this.replaceColumnNameStatusForParametrizedOrderTable(entity);
            case "registerType" -> "integrationRegisterType";
            case "isActive" -> "audit.isActive";
            default -> request;
        };
    }

    // Revisar metodo
    public String replaceColumnNameCreatedAtForParametrizedOrderTable(String entity) {
        return switch (entity) {
            case "costCenter", "store", "workPos", "integrationProfile" -> "created_at";
            case "integrations" -> "audit.createdAt";
            default -> "createdAt";
        };
    }

    // Revisar metodo
    public String replaceColumnNameStatusForParametrizedOrderTable(String entity) {
        return switch (entity) {
            case "compCategory" -> "compCategoryStatus";
            case "compTab" -> "compTabStatus";
            case "costCenter" -> "cost_center_status_id";
            case "store" -> "store_status_id";
            case "workPosCat" -> "workPosCatStatus";
            case "workPos" -> "work_position_status_id";
            default -> entity;
        };
    }

    // Metodo para validar si una cadena de texto cumple con una expresion regular.
    public boolean validatePattern(String word, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(word);

        return matcher.matches();
    }

    @Transactional(readOnly = true)
    public Page<Object[]> executeNativeQuery(String query, List<Object> queryParams, Pageable pageable) {
        Query nativeQuery = this.entityManager.createNativeQuery(query);

        // Setear los parámetros bind de la consulta
        for (int i = 0; i < queryParams.size(); i++) {
            nativeQuery.setParameter(i + 1, queryParams.get(i)); // Asignar parámetros desde queryParams
        }

        // Aplicar la paginación a la consulta
        applyPagination(nativeQuery, pageable);

        // Obtener los resultados paginados
        List<Object[]> resultList = nativeQuery.getResultList();

        // Crear un objeto Page a partir de los resultados y la paginación
        return new PageImpl<>(resultList, pageable, this.getResultCount(query, queryParams));
    }

    // Aplicar la paginación a la consulta nativa
    private void applyPagination(Query query, Pageable pageable) {
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());
    }

    private int getResultCount(String query, List<Object> queryParams) {
        // Crea una nueva consulta para contar el número total de resultados
        String countQuery = "SELECT COUNT(*) FROM (" + query + ") AS totalResults";

        // Crea la consulta nativa
        Query nativeCountQuery = entityManager.createNativeQuery(countQuery);

        // Setear los parámetros bind de la consulta
        for (int i = 0; i < queryParams.size(); i++) {
            nativeCountQuery.setParameter(i + 1, queryParams.get(i)); // Asignar parámetros desde queryParams
        }

        // Ejecuta la consulta y obtén el resultado
        Object result = nativeCountQuery.getSingleResult();

        // Devuelve el resultado como el total de resultados
        return result != null ? ((Number) result).intValue() : 0;
    }

    public String encodeImageToBase64(String imagePath) {
        byte[] imageBytes = null;
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(imagePath)) {
            if (inputStream == null) {
                throw new FileNotFoundException("File not found: " + imagePath);
            }
            imageBytes = inputStream.readAllBytes();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Base64.getEncoder().encodeToString(imageBytes);
    }

    public Map<String, Object> fillParamsEmailActivation(String username, String password) {
        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("username", username);
        templateModel.put("password", password);
        return templateModel;
    }

    public boolean validAccessForUatProfiles(String usernameCode) {
        return !(environment.equalsIgnoreCase("uat") &&
                ValidUserUatEnum.getValidUserUatEnum(usernameCode));
    }

    public static <T> T checkOptionalEmpty(Optional<T> optional, ExceptionCodeEnum exceptionCodeEnum) {
        if (optional.isEmpty()) {
            throw new NotFoundException(exceptionCodeEnum);
        }
        return optional.get();
    }

    public static String formatCurrency(Object value) {
        return new DecimalFormat("$#,##0.00", US_SYMBOLS).format(value);
    }
}
