package cracker;

import utils.Md5Utils;

public class BruteForceHashCracker implements HashCracker {
    public String crack(String hash) {
        return generer("", 4, hash);
    }

    private String generer(String motEnCours, int longueurMax, String hash) {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < alphabet.length(); i++) {
            String nouveauMot = motEnCours + alphabet.charAt(i);
            if (nouveauMot.length() <= longueurMax) {
                if (Md5Utils.md5(nouveauMot).equals(hash)) {
                    return nouveauMot;
                }
                String resultat = generer(nouveauMot, longueurMax, hash);
                if (resultat != null) {
                    return resultat;
                }
            }
        }
        return null;
    }
}
