package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires pour la classe Labyrinthe.
 */
public class LabyrintheTest {

    private Labyrinthe labyrinthe;

    @BeforeEach
    void setUp() {
        labyrinthe = new Labyrinthe(5, 5, true);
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
    void testAddAndRemoveObserver() throws FileNotFoundException {
        LabyrintheObserver observer = mock(LabyrintheObserver.class);

        labyrinthe.add(observer);
        labyrinthe.setTestLabyrinthe();
        verify(observer, atLeastOnce()).updateLabyrinthe(labyrinthe);

        labyrinthe.remove(observer);
        labyrinthe.move(1, 1);
        verifyNoMoreInteractions(observer);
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
        int oldX = labyrinthe.getPosX();
        int oldY = labyrinthe.getPosY();

        LabyrintheObserver obs = mock(LabyrintheObserver.class);
        labyrinthe.add(obs);

        labyrinthe.move(1, 1);
        assertEquals(1, labyrinthe.getPosX());
        assertEquals(1, labyrinthe.getPosY());
        verify(obs, atLeastOnce()).updateDeplacement(labyrinthe);

        // Si on essaie de se déplacer sur un mur -> ne bouge pas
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
    void testGenererLabyrintheCreeDesCellules() {
        LabyrintheObserver obs = mock(LabyrintheObserver.class);
        labyrinthe.add(obs);

        labyrinthe.genererLabyrinthe(30);

        assertNotNull(labyrinthe.getCells());
        assertNotNull(labyrinthe.getEntree());
        assertNotNull(labyrinthe.getSortie());
        assertEquals(30, labyrinthe.getPourcentage());

        verify(obs, atLeastOnce()).updateLabyrinthe(labyrinthe);
        verify(obs, atLeastOnce()).updateDeplacement(labyrinthe);
    }

    @Test
    void testGetNbCellFree() {
        labyrinthe.setTestLabyrinthe();
        int libres = labyrinthe.getNbCellFree();
        assertTrue(libres > 0);
        assertTrue(libres <= labyrinthe.getHeight() * labyrinthe.getWidth());
    }

    @Test
    void testGetCelluleLimites() {
        assertNull(labyrinthe.getCellule(-1, 0));
        assertNull(labyrinthe.getCellule(0, 10));
    }
}
