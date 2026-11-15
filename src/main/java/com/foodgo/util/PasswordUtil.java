package com.foodgo.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public final class PasswordUtil {
    private PasswordUtil(){}
    public static String hash(String password) throws Exception {
        byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);
        PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,120000,256);
        byte[] key=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        return Base64.getEncoder().encodeToString(salt)+":"+Base64.getEncoder().encodeToString(key);
    }
    public static boolean verify(String password,String stored) throws Exception {
        if(stored==null || !stored.contains(":"))return false;
        String[] parts=stored.split(":");
        byte[] salt=Base64.getDecoder().decode(parts[0]);
        byte[] expected=Base64.getDecoder().decode(parts[1]);
        PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,120000,256);
        byte[] actual=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        return java.security.MessageDigest.isEqual(expected,actual);
    }
}
