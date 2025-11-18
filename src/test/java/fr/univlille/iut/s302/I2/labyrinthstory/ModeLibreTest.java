package fr.univlille.iut.s302.I2.labyrinthstory;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.CountDownLatch;

import org.junit.jupiter.api.*;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;

/**
 * Tests unitaires de la classe ModeLibre.
 */
public class ModeLibreTest {

    private ModeLibre modeLibre;

    /**
     * Initialise la plateforme JavaFX avant tous les tests.
     * L'utilisation de JFXPanel permet de démarrer JavaFX même sans interface graphique.
     */
    @BeforeAll
    static void initToolkit() throws InterruptedException {
        // Force l'initialisation JavaFX
        new JFXPanel();

        // S'assure que le thread FX est prêt avant d'exécuter les tests
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(latch::countDown);
        latch.await();
    }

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