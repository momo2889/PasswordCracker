# PasswordCracker v1

Mini-projet réalisé dans le cadre du cours sur les patrons de conception. L'objectif était de coder un petit outil qui retrouve un mot de passe à partir de son empreinte MD5, en utilisant le patron **Simple Factory**.

## 1. Introduction

Dans une base de données, les mots de passe ne sont presque jamais stockés en clair. On garde plutôt leur empreinte (le hash), calculée avec une fonction de hachage comme MD5. Le problème, c'est qu'une fonction de hachage ne se "défait" pas : à partir du hash on ne peut pas revenir directement au mot de passe.

La seule façon de retrouver le mot d'origine, c'est d'essayer des mots, de les hacher un par un, et de comparer avec le hash qu'on cherche. C'est exactement ce que fait cet outil, avec deux méthodes différentes : par dictionnaire et par force brute.

## 2. Présentation du problème

L'outil s'appelle `passwordCracker`. On lui donne une méthode de cassage et un hash MD5, et il essaie de retrouver le mot de passe correspondant.

Deux méthodes sont disponibles :

- **DICO** : on part d'une liste de mots (un dictionnaire) et on teste chaque mot.
- **BRUTE** : on génère automatiquement toutes les combinaisons de lettres possibles jusqu'à une certaine longueur.

Exemple d'utilisation :

```
java Main -m DICO  -h 5f4dcc3b5aa765d61d8327deb882cf99
java Main -m BRUTE -h 0ac6cd34e2fac333bf0ee3cd06bdcf96
```

Résultat attendu :

```
Mot de passe trouvé : password
Durée : 0.012 secondes
```

ou, si rien n'est trouvé :

```
Mot de passe non trouvé.
```

## 3. Architecture

Le projet est organisé en petits packages pour séparer les responsabilités :

```
cracker/
    HashCracker.java              (l'interface commune)
    DictionaryHashCracker.java    (attaque par dictionnaire)
    BruteForceHashCracker.java    (attaque par force brute)
factory/
    HashCrackerFactory.java       (la fabrique)
utils/
    Md5Utils.java                 (calcul du hash MD5)
ressources/
    dictionnaire.txt              (liste de mots pour l'attaque DICO)
Main.java                         (le point d'entrée, l'application console)
```

L'idée est que toutes les méthodes de cassage se ressemblent de l'extérieur : on leur donne un hash, elles renvoient un mot de passe (ou rien). C'est pour ça qu'elles partagent la même interface `HashCracker`. Chaque méthode a sa propre classe, et c'est la fabrique qui décide laquelle créer selon ce que l'utilisateur demande.

Le calcul du MD5 est mis à part dans `Md5Utils` pour ne pas répéter le même code dans les deux stratégies.

## 4. Diagramme UML

```mermaid
classDiagram
    class HashCracker {
        <<interface>>
        +crack(String hash) String
    }
    class DictionaryHashCracker {
        +crack(String hash) String
    }
    class BruteForceHashCracker {
        +crack(String hash) String
    }
    class HashCrackerFactory {
        +create(String method) HashCracker
    }

    HashCracker <|.. DictionaryHashCracker
    HashCracker <|.. BruteForceHashCracker
    HashCrackerFactory ..> HashCracker : crée
```

Description rapide des classes :

- **HashCracker** : l'interface. Elle impose une seule méthode, `crack(hash)`, qui renvoie le mot de passe trouvé ou `null`.
- **DictionaryHashCracker** : parcourt le fichier dictionnaire, hache chaque mot et compare au hash recherché.
- **BruteForceHashCracker** : génère toutes les combinaisons de l'alphabet `a`–`z` jusqu'à 4 caractères et les teste une par une.
- **HashCrackerFactory** : reçoit le nom de la méthode ("dico" ou "brute") et renvoie la bonne stratégie.

## 5. Usage du patron Simple Factory

Le rôle de la fabrique est de centraliser la création des objets. Dans `Main`, je ne fais jamais `new DictionaryHashCracker()` ou `new BruteForceHashCracker()` directement. À la place :

```java
HashCracker cracker = HashCrackerFactory.create(type);
```

`Main` ne sait même pas quelle classe concrète il manipule, il connaît seulement l'interface `HashCracker`. C'est ce qui rend le code souple : si demain on change la façon de créer les objets, on ne touche qu'à la fabrique, pas au programme principal.

C'est aussi une application directe du polymorphisme : `cracker.crack(hash)` appelle la bonne version de `crack` selon l'objet réellement créé, sans que `Main` ait besoin de le savoir.

## 6. Résultats obtenus

J'ai testé les deux méthodes sur plusieurs hash du fichier `hashes.txt`.

| Méthode | Hash testé | Mot trouvé | Résultat |
|---------|-----------|------------|----------|
| DICO | 5f4dcc3b5aa765d61d8327deb882cf99 | password | trouvé, quasi instantané |
| DICO | 21232f297a57a5a743894a0e4a801fc3 | admin | trouvé |
| BRUTE | 0ac6cd34e2fac333bf0ee3cd06bdcf96 | papa | trouvé (4 lettres) |
| BRUTE | (mot de 6 lettres, ex. azerty) | — | non trouvé, normal : brute limité à 4 |

L'attaque par dictionnaire est très rapide quand le mot est dans la liste. La force brute reste rapide tant qu'on se limite à 4 caractères ; au-delà, le nombre de combinaisons explose (26⁴ ≈ 475 000, mais 26⁶ ≈ 300 millions).

Le temps d'exécution est affiché à la fin de chaque recherche grâce à `System.nanoTime()` dans `Main`.

**Vidéo de démonstration :** _(à ajouter — lien vers la vidéo de présentation, max 10 minutes)_

## 7. Difficultés rencontrées

La principale difficulté a été la **lenteur de la force brute**. Au début j'avais mis une longueur maximale de 6 caractères, et la recherche prenait un temps énorme. En regardant le nombre de combinaisons, j'ai compris que chaque caractère supplémentaire multiplie le travail par 26, donc revenir à la longueur 4 imposée par la consigne a réglé le problème.

L'autre point qui m'a demandé de la réflexion, c'est la **récursivité** de la génération des mots dans la force brute, en particulier comprendre pourquoi il faut renvoyer le résultat de l'appel récursif pour le faire "remonter" jusqu'à l'appelant.

Enfin, il a fallu faire attention au **format du hash** : MD5 produit une chaîne en minuscules, donc la comparaison doit se faire avec un hash en minuscules aussi, sinon on ne trouve jamais rien.

## 8. Conclusion

Ce mini-projet m'a permis de mettre en pratique le patron Simple Factory sur un cas concret. J'ai vu comment une interface commune plus une fabrique permettent d'ajouter facilement des méthodes de cassage sans toucher au programme principal. L'outil fonctionne pour les deux méthodes demandées et affiche le temps d'exécution.

La limite principale reste la force brute, qui n'est utilisable que sur des mots de passe courts. Pour une vraie utilisation il faudrait des dictionnaires plus gros et des optimisations, mais ce n'était pas l'objectif ici.

## Questions de réflexion

**1. Quels avantages apporte la fabrique simple ?**

Elle centralise la création des objets à un seul endroit. Le reste du programme n'a pas besoin de connaître les classes concrètes, il travaille seulement avec l'interface. Le code est donc plus clair et plus facile à maintenir : si on change la manière de construire un cracker, on ne modifie qu'un seul fichier.

**2. Quels sont ses inconvénients ?**

À chaque fois qu'on ajoute une nouvelle méthode de cassage, il faut modifier la fabrique (ajouter un `if`). La classe grossit avec le temps, et surtout on est obligé de rouvrir un fichier existant à chaque ajout. Ce n'est donc pas la solution la plus évolutive.

**3. Que faut-il modifier lorsqu'une nouvelle stratégie est ajoutée ?**

Deux choses : créer la nouvelle classe qui implémente `HashCracker`, et ajouter une condition dans `HashCrackerFactory.create(...)` pour qu'elle sache la construire. Le reste du programme (`Main`) n'a pas besoin de changer.

**4. La fabrique respecte-t-elle le principe Open/Closed ?**

Non, pas complètement. Le principe Open/Closed dit qu'une classe devrait être ouverte à l'extension mais fermée à la modification. Or ici, ajouter une stratégie oblige à modifier la fabrique. On corrige cette limite dans le mini-projet suivant, avec un patron plus adapté (Factory Method / Abstract Factory).
