package fr.univlille.iut.s302.I2.labyrinthstory;

import static org.junit.jupiter.api.Assertions.*;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLibre.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import org.junit.jupiter.api.*;

/**
 * Tests unitaires de la classe ModeLibre.
 */
public class ModeLibreTest {

    private ModeLibre modeLibre;

    @BeforeEach
    void setUp() {
        modeLibre = new ModeLibre();
    }

    @Test
    void test_creation_par_defaut() {
        modeLibre.creerLabyrinthe();
        assertEquals(15, modeLibre.getH());
        assertEquals(10, modeLibre.getW());
        assertEquals(0.5, modeLibre.getP());
        assertNotNull(modeLibre.getLabyrinthe(), "Le labyrinthe ne doit pas être null");
    }

    @Test
    void testCreationAvecParametres() {
        modeLibre.creerLabyrinthe();
        assertEquals(15, modeLibre.getH());
        assertEquals(10, modeLibre.getW());
        assertEquals(0.5, modeLibre.getP());
        assertNotNull(modeLibre.getLabyrinthe());
    }

    @Test
    void testSettersEtGetters() {
        modeLibre.setH(25);
        modeLibre.setW(30);
        modeLibre.setP(0.9);

        assertEquals(25, modeLibre.getH());
        assertEquals(30, modeLibre.getW());
        assertEquals(0.9, modeLibre.getP());
    }

    @Test
    void testLabyrintheGenereCorrectement() {
        modeLibre.creerLabyrinthe();

        Labyrinthe laby = modeLibre.getLabyrinthe();
        assertNotNull(laby, "Le labyrinthe doit être instancié");
        assertEquals(15, modeLibre.getH());
        assertEquals(10, modeLibre.getW());
    }
}