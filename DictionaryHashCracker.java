import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class DictionaryHashCracker implements HashCracker {
    public String crack(String hash) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("rockyou.txt"));
            String ligne;
            while ((ligne = br.readLine()) != null) {
                // on hache chaque mot du fichier
                String hashedWord = md5(ligne);
                // on compare avec hash
                // si ça matche → on retourne le mot
                if (hashedWord.equals(hash)) {
                    br.close();
                    return ligne;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return null;
    }
}