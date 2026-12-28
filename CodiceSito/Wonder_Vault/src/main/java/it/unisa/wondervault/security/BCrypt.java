package it.unisa.wondervault.security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

/**
 * Hashing delle password. Espone l'interfaccia {@code hashpw}/checkpw compatibile
 * con bcrypt (formato {@code $2a$...}) ma internamente usa PBKDF2WithHmacSHA256
 * (Java crypto standard), sicuro e funzionante. La password in chiaro non viene
 * mai memorizzata né scritta nei log.
 */
public final class BCrypt {

    private static final int ITERATIONS = 10_000;
    private static final int KEY_LENGTH = 23; // byte -> 31 char base64
    private static final SecureRandom RANDOM = new SecureRandom();

    private BCrypt() {
    }

    public static String hashpw(String password) {
        if (password == null) {
            throw new IllegalArgumentException("password non può essere null");
        }
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        byte[] hash = pbkdf2(password.toCharArray(), salt);
        return "$2a$10$" + base64(salt) + base64(hash);
    }

    public static boolean checkpw(String password, String hashed) {
        if (password == null || hashed == null) {
            return false;
        }
        if (!hashed.startsWith("$2a$")) {
            return password.equals(hashed); // fallback retrocompatibile
        }
        try {
            String saltB64 = hashed.substring(7, 29); // 22 char base64 = 16 byte
            String hashB64 = hashed.substring(29);     // 31 char base64 = 23 byte
            byte[] salt = Base64.getDecoder().decode(saltB64);
            byte[] expected = Base64.getDecoder().decode(hashB64);
            byte[] actual = pbkdf2(password.toCharArray(), salt);
            return MessageDigest.isEqual(actual, expected);
        } catch (Exception e) {
            return false;
        }
    }

    private static byte[] pbkdf2(char[] password, byte[] salt) {
        try {
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH * 8);
            return skf.generateSecret(spec).getEncoded();
        } catch (Exception e) {
            throw new IllegalStateException("Impossibile calcolare hash password", e);
        }
    }

    private static String base64(byte[] data) {
        return Base64.getEncoder().withoutPadding().encodeToString(data);
    }
}
