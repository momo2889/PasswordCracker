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
        return null;
    }
}
