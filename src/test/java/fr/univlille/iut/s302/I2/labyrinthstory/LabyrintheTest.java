package fr.univlille.iut.s302.I2.labyrinthstory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.atomic.AtomicBoolean;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Utilisateur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

/**
 * Tests unitaires pour la classe Labyrinthe.
 */
public class LabyrintheTest {

    private Labyrinthe labyrinthe;
    private Utilisateur utilisateur = new Utilisateur("TestUser");

    @BeforeEach
    void setUp() {
        labyrinthe = new Labyrinthe(5, 5, true, new ModeLibre(), 0, 0);
    }

    @Test
    void testInitialisationLabyrinthe() {
        assertEquals(5, labyrinthe.getHeight());
        assertEquals(5, labyrinthe.getWidth());
        assertTrue(labyrinthe.isCanSeeAll());
        assertEquals(0, labyrinthe.getPosX());
        assertEquals(0, labyrinthe.getPosY());
    }


    @Test
    void testSetTestLabyrinthe() {
        labyrinthe.setTestLabyrinthe();

        Cellule[][] cells = labyrinthe.getCells();
        assertNotNull(cells);
        assertTrue(cells[3][3].isMur());
        assertTrue(cells[3][4].isMur());
        assertFalse(cells[0][0].isMur());
    }

    @Test
    void testMoveDansUneCelluleLibre() {
        labyrinthe.setTestLabyrinthe();

        AtomicBoolean moved = new AtomicBoolean(false);
        LabyrintheObserver obs = new LabyView() {
            @Override
            public void updateLabyrinthe(Labyrinthe l) {}
            @Override
            public void updateDeplacement(Labyrinthe l) {
                moved.set(true);
            }
            @Override
            public void setControleur(LabyrintheControleur controleur) {
                throw new UnsupportedOperationException("Unimplemented method 'setControleur'");
            }
        };
        labyrinthe.add(obs);

        labyrinthe.move(1, 1);
        assertEquals(1, labyrinthe.getPosX());
        assertEquals(1, labyrinthe.getPosY());
        assertTrue(moved.get(), "Observer should be notified of movement");

        // Déplacement sur un mur : ne bouge pas
        labyrinthe.move(3, 3);
        assertEquals(1, labyrinthe.getPosX());
        assertEquals(1, labyrinthe.getPosY());
    }

    @Test
    void testMoveHorsLimite() {
        labyrinthe.setTestLabyrinthe();
        labyrinthe.move(-1, 0);
        assertEquals(0, labyrinthe.getPosX());
        assertEquals(0, labyrinthe.getPosY());
    }

    @Test
    void testEntreeEtSortie() {
        labyrinthe.entreeSortie();

        assertNotNull(labyrinthe.getEntree());
        assertNotNull(labyrinthe.getSortie());

        Cellule entree = labyrinthe.getEntree();
        Cellule sortie = labyrinthe.getSortie();

        assertFalse(entree.isMur());
        assertFalse(sortie.isMur());
    }

    @Test
    void testIsCellNotAWall() {
        labyrinthe.setTestLabyrinthe();
        assertTrue(labyrinthe.isCellNotAWall(0, 0));
        assertFalse(labyrinthe.isCellNotAWall(3, 3));
    }

    @Test
    void testGetCelluleLimites() {
        assertNull(labyrinthe.getCellule(-1, 0));
        assertNull(labyrinthe.getCellule(0, 10));
    }
}
