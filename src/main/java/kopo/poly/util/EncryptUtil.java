package kopo.poly.util;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class EncryptUtil {

    // SHA-256 해시 시 사용되는 Salt 값
    private static final String addMessage = "PolyDataAnalysis";

    // AES CBC 초기 벡터(IV), 복호화 시 동일해야 함
    private static final byte[] ivBytes = new byte[16];

    // AES 대칭키 값 (16바이트 = 128bit)
    private static final String key = "PolyTechnic12345";

    /**
     * 단방향 해시 암호화 (SHA-256)
     *
     * @param str 원본 문자열
     * @return 64자리 Hex 문자열
     */
    public static String encHashSHA256(String str) {
        String result;
        String plainText = str + addMessage; // 입력 문자열에 Salt 결합

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(plainText.getBytes());
            byte[] hash = digest.digest();

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            result = sb.toString();

        } catch (NoSuchAlgorithmException e) {
            result = ""; // SHA-256 생성 실패 시 빈 값
        }

        return result;
    }

    /**
     * AES 128 CBC 암호화
     *
     * @param str 원본 문자열
     * @return Base64로 인코딩된 암호문
     */
    public static String encAES128CBC(String str) throws NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidKeyException, InvalidAlgorithmParameterException,
            IllegalBlockSizeException, BadPaddingException {

        byte[] textBytes = str.getBytes(StandardCharsets.UTF_8);
        SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

        byte[] encrypted = cipher.doFinal(textBytes);
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * AES 128 CBC 복호화
     *
     * @param str Base64로 인코딩된 암호문
     * @return 복호화된 원본 문자열
     */
    public static String decAES128CBC(String str) throws NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidKeyException, InvalidAlgorithmParameterException,
            IllegalBlockSizeException, BadPaddingException {

        byte[] encryptedBytes = Base64.getDecoder().decode(str);
        SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

        byte[] decrypted = cipher.doFinal(encryptedBytes);
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    ssssssss
}