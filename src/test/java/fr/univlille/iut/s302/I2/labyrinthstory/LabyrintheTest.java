package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLibre.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.utilisateurManager.Utilisateur;
import org.junit.jupiter.api.*;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Labyrinthe.
 */
public class LabyrintheTest {

    private Labyrinthe labyrinthe;
    private Utilisateur utilisateur = new Utilisateur("TestUser");

    @BeforeEach
    void setUp() {
        labyrinthe = new Labyrinthe(5, 5, true, new ModeLibre(), 0, 0, new ArrayList<>());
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

        labyrinthe.move(0, 1);
        assertEquals(0, labyrinthe.getPosX());
        assertEquals(1, labyrinthe.getPosY());

        // Déplacement sur un mur : ne bouge pas
        labyrinthe.move(3, 3);
        assertEquals(0, labyrinthe.getPosX());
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
