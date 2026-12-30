package fungsi;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Hash password satu arah untuk tabel {@code user} dan {@code admin} (F-03, issue #194).
 *
 * <p>Sebelumnya password disimpan dengan MySQL {@code AES_ENCRYPT(...,'windi')}
 * — enkripsi reversibel dengan kunci statis publik, sehingga semua password
 * staf dapat didekripsi dalam satu query bila database bocor.
 *
 * <p>Format baru: {@code pbkdf2$<iterations>$<base64-salt>$<base64-hash>}
 * (PBKDF2WithHmacSHA256, salt acak per password). Verifikasi bersifat
 * transisional: nilai lama {@code AES_ENCRYPT} tetap diverifikasi lewat
 * jalur SQL legacy di {@code akses.setData} / {@code Sequel}, lalu
 * ditingkatkan (upgrade) ke hash PBKDF2 saat login berhasil. Penghapusan
 * dukungan nilai lama dilakukan terpisah setelah semua akun bermigrasi.</p>
 */
public final class PasswordHash {

    private static final String PREFIX = "pbkdf2$";
    private static final int ITERATIONS = 210_000;
    private static final int SALT_BYTES = 16;
    private static final int KEY_BITS = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    private PasswordHash() {
    }

    /** Hash password baru. */
    public static String hash(String password) {
        if (password == null) {
            return null;
        }
        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        byte[] hash = pbkdf2(password.toCharArray(), salt, ITERATIONS);
        Base64.Encoder enc = Base64.getEncoder();
        return PREFIX + ITERATIONS + "$" + enc.encodeToString(salt) + "$" + enc.encodeToString(hash);
    }

    /** True bila nilai tersimpan sudah berupa hash PBKDF2. */
    public static boolean isHashed(String stored) {
        return stored != null && stored.startsWith(PREFIX);
    }

    /**
     * Verifikasi password terhadap nilai tersimpan.
     * Mendukung format PBKDF2; nilai non-PBKDF2 (legacy AES_ENCRYPT sebagai
     * byte mentah) selalu {@code false} di sini — jalur legacy ditangani
     * pemanggil lewat query SQL, bukan di sini.
     */
    public static boolean verify(String password, String stored) {
        if (password == null || !isHashed(stored)) {
            return false;
        }
        try {
            String[] parts = stored.split("\\$", -1);
            if (parts.length != 4) {
                return false;
            }
            int iterations = Integer.parseInt(parts[1]);
            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expected = Base64.getDecoder().decode(parts[3]);
            byte[] actual = pbkdf2(password.toCharArray(), salt, iterations);
            return MessageDigest.isEqual(expected, actual);
        } catch (RuntimeException ex) {
            return false;
        }
    }

    private static byte[] pbkdf2(char[] password, byte[] salt, int iterations) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, KEY_BITS);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException ex) {
            throw new IllegalStateException("PBKDF2WithHmacSHA256 tidak tersedia", ex);
        }
    }

    /** Ubah byte mentah hasil AES_DECRYPT menjadi String (helper transisi). */
    public static String bytesToString(byte[] bytes) {
        return bytes == null ? null : new String(bytes, StandardCharsets.UTF_8);
    }
}
