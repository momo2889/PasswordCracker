package cracker;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import utils.Md5Utils;

public class DictionaryHashCracker implements HashCracker {
    public String crack(String hash) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("ressources/dictionnaire.txt"));
            String ligne;
            while ((ligne = br.readLine()) != null) {
                // on hache chaque mot du fichier
                String hashedWord = Md5Utils.md5(ligne);
                // on compare avec hash, si ça matche → on retourne le mot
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
