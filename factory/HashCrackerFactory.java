package factory;

import cracker.BruteForceHashCracker;
import cracker.DictionaryHashCracker;
import cracker.HashCracker;

public class HashCrackerFactory {
    public static HashCracker create(String type) {
        if (type.equalsIgnoreCase("dico")) {
            return new DictionaryHashCracker();
        }
        if (type.equalsIgnoreCase("brute")) {
            return new BruteForceHashCracker();
        }
        // Ajouter d'autres types de HashCracker si nécessaire
        return null;
    }
}
