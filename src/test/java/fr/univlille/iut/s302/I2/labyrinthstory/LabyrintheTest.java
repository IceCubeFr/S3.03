package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.UneFile;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LabyrintheTest {

    private Labyrinthe laby;
    private FakeObserver observer;


    static class FakeObserver implements LabyrintheObserver {

        boolean labyUpdated = false;
        boolean moveUpdated = false;
        boolean paintCalled = false;
        boolean closed = false;
        LabyrintheControleur controller = null;

        @Override
        public void updateLabyrinthe(Labyrinthe labyrinthe) throws FileNotFoundException {
            labyUpdated = true;
        }

        @Override
        public void updateDeplacement(Labyrinthe labyrinthe) {
            moveUpdated = true;
        }


        @Override
        public void setControleur(LabyrintheControleur controleur) {
            this.controller = controleur;
        }

        @Override
        public void paintLaby() {
            paintCalled = true;
        }

        @Override
        public void close() {
            closed = true;
        }
    }

    @BeforeEach
    void setUp() {
        observer = new FakeObserver();
        ArrayList<LabyrintheObserver> obs = new ArrayList<>();
        obs.add(observer);

        laby = new Labyrinthe(10, 10, false, (score, e, c) -> {}, -1, 0, obs);
    }

    @Test
    void testConstructor() {
        assertEquals(10, laby.getHeight());
        assertEquals(10, laby.getWidth());
        assertFalse(laby.isCanSeeAll());
        assertEquals(0, laby.getPosX());
        assertEquals(0, laby.getPosY());
    }


    @Test
    void testSetTestLabyrinthe() {
        laby.setTestLabyrinthe();

        assertNotNull(laby.getCellule(0, 0));
        assertTrue(observer.labyUpdated);

        // murs forcés
        assertTrue(laby.getCellule(3, 3).isMur());
        assertTrue(laby.getCellule(3, 4).isMur());
    }

    @Test
    void testGetCellule() {
        laby.setTestLabyrinthe();
        assertNotNull(laby.getCellule(1, 1));
        assertNull(laby.getCellule(-1, 3));
        assertNull(laby.getCellule(3, 15));
    }


    @Test
    void testMoveLegal() {
        laby.setTestLabyrinthe();

        assertTrue(laby.isMoveLegal(0, 1));
        assertTrue(laby.isMoveLegal(1, 0));
        assertFalse(laby.isMoveLegal(2, 2));
    }

    @Test
    void testMoveUpdatesObserver() {
        laby.setTestLabyrinthe();

        laby.move(0, 1); // déplacement légal
        assertEquals(0, laby.getPosX());
        assertEquals(1, laby.getPosY());
        assertTrue(observer.moveUpdated);
    }

    @Test
    void testMoveRefusedOnWall() {
        laby.setTestLabyrinthe();
        laby.move(3, 3); // mur

        // position ne bouge pas
        assertEquals(0, laby.getPosX());
        assertEquals(0, laby.getPosY());
    }

    // ============================
    //   TEST entrée et sortie
    // ============================
    @Test
    void testEntreeSortie() {
        laby.setTestLabyrinthe();
        laby.entreeSortie();

        assertNotNull(laby.getEntree());
        assertNotNull(laby.getSortie());
        assertEquals(2, laby.getPosX());
        assertEquals(0, laby.getPosY());
    }

    // ============================
    //   TEST observers notify()
    // ============================
    @Test
    void testNotifyLabyrinthe() {
        laby.setTestLabyrinthe();
        assertTrue(observer.labyUpdated);
    }

    @Test
    void testNotifyDeplacement() {
        laby.setTestLabyrinthe();
        laby.move(0, 1);
        assertTrue(observer.moveUpdated);
    }

    // ============================
    //   TEST Chemin + Setters/Getters
    // ============================


    @Test
    void testSetPourcentage() {
        laby.setPourcentage(42);
        assertEquals(42, laby.getPourcentage());
    }

    @Test
    void testSetMinMaxChemin() {
        laby.setMinChemin(10);
        laby.setMaxChemin(40);

        assertEquals(10, laby.getMinChemin());
        assertEquals(40, laby.getMaxChemin());
    }
}
