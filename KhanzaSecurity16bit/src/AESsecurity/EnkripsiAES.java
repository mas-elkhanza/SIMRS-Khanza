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
    // Tanpa env, enkripsi/dekripsi gagal (fail-closed) — tidak ada
    // kunci default yang dapat dipakai untuk membuka database.xml.
    private static String kunciEnv(String namaEnv) {
        String nilai = System.getenv(namaEnv);
        if (nilai == null || nilai.length() != 16) {
            throw new IllegalStateException("[SIMRS Khanza] F-04: environment " + namaEnv
                    + " wajib diisi tepat 16 karakter (kunci/IV AES-128 per instalasi).");
        }
        return nilai;
    }

    public static String decrypt(String encrypted) {
        String key = kunciEnv("KHANZA_AES_KEY");
        String initVector = kunciEnv("KHANZA_AES_IV");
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
        String key = kunciEnv("KHANZA_AES_KEY");
        String initVector = kunciEnv("KHANZA_AES_IV");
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
