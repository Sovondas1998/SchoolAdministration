package com.sovon.miniProject.StudentRegistration.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class Encryption {

    private static final String ALGORITHM = "AES";
    private static final byte[] KEY = "MySuperSecretKey".getBytes();

    public static String encrypt(String val){
        try {
            SecretKeySpec secretKey = new SecretKeySpec(KEY,ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            return Base64.getEncoder().encodeToString(cipher.doFinal(val.getBytes()));
        }
        catch (Exception e){
            throw new RuntimeException("Error encrypting"+e.getMessage());
        }
    }

    public static String decrypt(String encryptedVal){
        try{
            SecretKeySpec secretKey = new SecretKeySpec(KEY,ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE,secretKey);
            return new String(cipher.doFinal(Base64.getDecoder().decode(encryptedVal)));
        }
        catch (Exception e){
            throw new RuntimeException("Error Decrypting" +e.getMessage());
        }
    }

}
