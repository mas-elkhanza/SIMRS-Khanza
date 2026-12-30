/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package AESsecurity;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;


/**
 *
 * @author khanzamedia
 */
public class EnkripsiAES {
    // F-04 (#194): kunci/IV tidak lagi hardcoded di source publik.
    // Isi per instalasi lewat environment variable:
    //   KHANZA_AES_KEY  (tepat 16 karakter untuk AES-128)
    //   KHANZA_AES_IV   (tepat 16 karakter)
    // Fallback ke nilai legacy HANYA agar instalasi lama tetap membaca
    // setting/database.xml yang sudah terenkripsi; nilai legacy wajib
    // dirotasi (enkripsi ulang database.xml) sebelum produksi.
    private static final String LEGACY_KEY = "Bar12345Bar12345";
    private static final String LEGACY_IV = "sayangsamakhanza";
    private static String key = envOrLegacy("KHANZA_AES_KEY", LEGACY_KEY);
    private static String initVector = envOrLegacy("KHANZA_AES_IV", LEGACY_IV);

    private static String envOrLegacy(String namaEnv, String legacy) {
        String nilai = System.getenv(namaEnv);
        if (nilai == null || nilai.length() != 16) {
            if (nilai != null && !nilai.isEmpty()) {
                System.err.println("[SIMRS Khanza] PERINGATAN F-04: " + namaEnv
                        + " harus tepat 16 karakter, memakai fallback legacy.");
            }
            return legacy;
        }
        return nilai;
    }
        
    public static String decrypt(String encrypted) {
        try {
            IvParameterSpec iv = new IvParameterSpec(initVector.getBytes("UTF-8"));
            SecretKeySpec skeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);

            byte[] original = cipher.doFinal(Base64.decodeBase64(encrypted));

            return new String(original);
        } catch (Exception ex) {
            System.out.println("Ciluk Baaaaaaaa!!!!!");
        }

        return null;
    }
    
    public static String encrypt(String value) {
        try {
            IvParameterSpec iv = new IvParameterSpec(initVector.getBytes("UTF-8"));
            SecretKeySpec skeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);

            byte[] encrypted = cipher.doFinal(value.getBytes());
            return Base64.encodeBase64String(encrypted);
        } catch (Exception ex) {
            System.out.println("Ciluk Baaaaaaaa!!!!!");
        }

        return null;
    }
    
}
