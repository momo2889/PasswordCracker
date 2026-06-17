import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DictionaryHashCracker implements HashCracker {
    public String crack(String hash) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("pwd.txt"));
            String ligne;
            while ((ligne = br.readLine()) != null) {
                // on hache chaque mot du fichier
                // on compare avec hash
                // si ça matche → on retourne le mot
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return null;
    }
}