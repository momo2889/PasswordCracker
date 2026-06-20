import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public interface HashCracker {
    String crack(String hash);
    default public String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] array = md.digest(input.getBytes());
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < array.length; i++) {
                sb.append(String.format("%02x", array[i]));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // Handle error
            System.out.println("Erreur : " + e.getMessage());
        }
        return null;
    }
}