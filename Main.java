import cracker.HashCracker;
import factory.HashCrackerFactory;

public class Main {
    public static void main(String[] args) {
        String type = null;
        String hash = null;

        // Lecture des flags -m <methode> et -h <hash> (dans n'importe quel ordre)
        for (int i = 0; i < args.length - 1; i++) {
            if (args[i].equals("-m")) {
                type = args[i + 1];
            } else if (args[i].equals("-h")) {
                hash = args[i + 1];
            }
        }

        if (type == null || hash == null) {
            System.out.println("Usage: java Main -m <brute|dico> -h <hash>");
            return;
        }

        HashCracker cracker = HashCrackerFactory.create(type);
        if (cracker != null) {
            long debut = System.nanoTime();
            String result = cracker.crack(hash);
            double duree = (System.nanoTime() - debut) / 1e9;
            System.out.println("Durée : " + duree + " secondes");
            if (result != null) {
                System.out.println("Mot de passe trouvé : " + result);
            } else {
                System.out.println("Mot de passe non trouvé.");
            }
        } else {
            System.out.println("Type de cracker inconnu.");
        }
    }
}
