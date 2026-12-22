package com.formation.ci;

/**
 * Petite application utilisée pour démontrer l'Intégration Continue.
 */
public class App {

    /** Construit un message de bienvenue. */
    public static String saluer(String nom) {
        if (nom == null || nom.isBlank()) {
            return "Bonjour DevOps !";
        }
        return "Bonjour " + nom.trim() + " !";
    }

    /** Additionne deux entiers. */
    public static int additionner(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        String nom = args.length > 0 ? args[0] : null;
        System.out.println(saluer(nom));
        System.out.println("2 + 3 = " + additionner(2, 3));
    }
}
// test CI
// test polling
// preuve polling
