public class BruteForceHashCracker implements HashCracker {
    public String crack(String hash) {
        return generer("", 4, hash); // Générer des mots de longueur maximale 4
    }

    private String generer(String motEnCours, int longueurMax, String hash) {
        String alphabet = "abcdefghijklm"; // Alphabet utilisé pour générer les mots
        for (int i = 0; i < alphabet.length(); i++) {
            String nouveauMot = motEnCours + alphabet.charAt(i);
            if (nouveauMot.length() <= longueurMax) {
                // Hacher le mot généré et comparer avec le hash donné
                String hashGenere = md5(nouveauMot);
                if (hashGenere.equals(hash)) {
                    return nouveauMot; // Mot trouvé
                }
                // Appel récursif pour générer des mots plus longs
                String resultat = generer(nouveauMot, longueurMax, hash);
                if (resultat != null) {
                    return resultat; // Retourner le mot trouvé dans l'appel récursif
                }
            }
        }
        // Implémentation de la méthode de force brute pour cracker le hash
        // Vous pouvez générer toutes les combinaisons possibles de caractères
        // et les hacher pour les comparer avec le hash donné
        return null; // Retourner le mot trouvé ou null si non trouvé
    }
}