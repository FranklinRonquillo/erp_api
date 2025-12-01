package co.com.flexiespumas.erp.services.utils;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.exceptions.InternalServerException;
import jakarta.annotation.PostConstruct;

@Service
public class EncryptionUtilService {
    
    private String key;

    public static String keyEncryptor;

    @Value("${key.encryptor.password}")
    public void setKey(String key) {
        this.key = key;
    }

    @PostConstruct
    public void init() {
        keyEncryptor = key;
    }

    public static String encrypt(String data) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(keyEncryptor.getBytes(), "AES");
        
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(ExceptionCodeEnum.C01PLATT33);
        }
    }

    public static String decrypt(String encryptedData) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(keyEncryptor.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);
            byte[] decrypted = cipher.doFinal(decodedBytes);
            return new String(decrypted);
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(ExceptionCodeEnum.C01PLATT34);
        }
        
    }
}
