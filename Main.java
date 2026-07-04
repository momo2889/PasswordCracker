import cracker.HashCracker;
import factory.HashCrackerFactory;

public class Main {
    public static void main(String[] args) {
        if (args.length < 4) {
            System.out.println("Usage: java Main <type> <hash>");
            return;
        }
        else {
            String type = args[1];
            String hash = args[3];
            HashCracker cracker = HashCrackerFactory.create(type);
            if (cracker != null) {
                String result = cracker.crack(hash);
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
}
