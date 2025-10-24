package fr.univlille.iut.s302.I2.labyrinthstory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.concurrent.CountDownLatch;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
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
    void test_creation_par_defaut() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            modeLibre.creerLabyrinthe();
            latch.countDown();
        });
        latch.await();

        assertEquals(15, modeLibre.getH());
        assertEquals(10, modeLibre.getW());
        assertEquals(0.5, modeLibre.getP());
        assertNotNull(modeLibre.getLabyrinthe(), "Le labyrinthe ne doit pas être null");
        assertNotNull(modeLibre.getLabyView(), "La vue ne doit pas être null");
        assertNotNull(modeLibre.getLabyControleur(), "Le contrôleur ne doit pas être null");
    }

    @Test
    void testCreationAvecParametres() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            modeLibre.creerLabyrinthe(20, 12, 0.75);
            latch.countDown();
        });
        latch.await();

        assertEquals(20, modeLibre.getH());
        assertEquals(12, modeLibre.getW());
        assertEquals(0.75, modeLibre.getP());
        assertNotNull(modeLibre.getLabyrinthe());
        assertNotNull(modeLibre.getLabyView());
        assertNotNull(modeLibre.getLabyControleur());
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
    void testLabyrintheGenereCorrectement() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            modeLibre.creerLabyrinthe(10, 8, 0.4);
            latch.countDown();
        });
        latch.await();

        Labyrinthe laby = modeLibre.getLabyrinthe();
        assertNotNull(laby, "Le labyrinthe doit être instancié");
        assertEquals(10, modeLibre.getH());
        assertEquals(8, modeLibre.getW());
    }
}