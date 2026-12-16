import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordHasher {
    // Check the current number on the OWASP Password Storage Cheat Sheet
    private static final int ITERATIONS = 600000;
    private static final int KEY_BITS = 256;

    // Makes a random 16-byte salt and returned as text to fit Users table
    public static String newSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    // Combines password and salt into a hash and returned as text
    public static String hash(String password, String salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                Base64.getDecoder().decode(salt),
                ITERATIONS, KEY_BITS);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] result = factory.generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(result);
        } catch (Exception e) {
            // A failure here is a setup problem not a user mistake
            throw new IllegalStateException("Password hashing failed", e);
        }
    }

    // Switched from .equals to MessageDigest for better security focus design and avoid timing leaks
    public static boolean verify(String password, String salt, String storedHash) {
        try {
            return MessageDigest.isEqual(
                Base64.getDecoder().decode(storedHash),
                Base64.getDecoder().decode(hash(password, salt))
            );
        } catch (IllegalArgumentException | IllegalStateException e) {
            return false;  // Corrupted row, fail the login dont crash the app
        }
    }
}
