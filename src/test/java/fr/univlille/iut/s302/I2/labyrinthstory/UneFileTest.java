package fr.univlille.iut.s302.I2.labyrinthstory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.UneFile;

/**
 * Classe de test unitaire pour la classe UneFile.
 */
public class UneFileTest {

    private UneFile<Integer> file;

    @BeforeEach
    void setUp() {
        file = new UneFile<>(3);
    }

    @Test
    void testNouvelleFileEstVide() {
        assertTrue(file.isEmpty());
        assertFalse(file.isFull());
        assertEquals(0, file.getSize());
    }

    @Test
    void testAjoutEtSuppressionSimple() {
        file.add(10);
        assertFalse(file.isEmpty());
        assertEquals(1, file.getSize());
        assertEquals(10, file.sommet());
        assertEquals(10, file.remove());
        assertTrue(file.isEmpty());
    }

    @Test
    void testOrdreFIFO() {
        file.add(1);
        file.add(2);
        file.add(3);
        assertEquals(1, file.remove());
        assertEquals(2, file.remove());
        assertEquals(3, file.remove());
        assertTrue(file.isEmpty());
    }

    @Test
    void testAjoutDepasseCapacite() {
        file.add(1);
        file.add(2);
        file.add(3);
        assertThrows(IllegalStateException.class, () -> file.add(4));
    }

    @Test
    void testRemoveSurFileVide() {
        assertThrows(NoSuchElementException.class, () -> file.remove());
    }

    @Test
    void testSommetSurFileVide() {
        assertThrows(NoSuchElementException.class, () -> file.sommet());
    }

    @Test
    void testComportementCirculaire() {
        file.add(1);
        file.add(2);
        file.add(3);
        assertEquals(1, file.remove());
        file.add(4); // doit se placer au début du tableau (comportement circulaire)
        assertEquals(2, file.remove());
        assertEquals(3, file.remove());
        assertEquals(4, file.remove());
        assertTrue(file.isEmpty());
    }

    @Test
    void testContains() {
        file.add(5);
        file.add(8);
        assertTrue(file.contains(5));
        assertFalse(file.contains(2));
    }

    @Test
    void testContainsSurFileVide() {
        assertThrows(NoSuchElementException.class, () -> file.contains(42));
    }

    @Test
    void testGetElt() {
        file.add(10);
        file.add(20);
        assertEquals(10, file.getElt(0));
        assertEquals(20, file.getElt(1));
    }

    @Test
    void testGetEltSurFileVide() {
        assertThrows(NoSuchElementException.class, () -> file.getElt(0));
    }

    @Test
    void testIndicesTeteEtQueue() {
        assertEquals(0, file.getTete());
        assertEquals(0, file.getQueue());
        file.add(1);
        assertEquals(1, file.getTete());
        assertEquals(0, file.getQueue());
        file.remove();
        assertEquals(1, file.getQueue());
    }
}
