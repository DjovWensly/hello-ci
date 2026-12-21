package com.formation.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void saluerAvecUnNom() {
        assertEquals("Bonjour Djov !", App.saluer("Djov"));
    }

    @Test
    void saluerSansNom() {
        assertEquals("Bonjour DevOps !", App.saluer("  "));
    }

    @Test
    void additionner() {
        assertEquals(5, App.additionner(2, 3));
    }
}
