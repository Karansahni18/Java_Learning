import java.security.SecureRandom;
import java.util.Base64;

public class Main {

    public static void main(String[] args) {

    }

    public static String generateSecureToken(int byteLength) {
        if (byteLength <= 0) {
            throw new IllegalArgumentException("byteLength must be greater than zero");
        }


        byte[] bytes = new byte[byteLength];

        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
