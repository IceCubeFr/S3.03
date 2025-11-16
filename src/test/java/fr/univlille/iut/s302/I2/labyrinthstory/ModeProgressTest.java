package fr.univlille.iut.s302.I2.labyrinthstory;


import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Utilisateur;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class ModeProgressTest {
    private ModeProgress mp;
    private Utilisateur user;

    @BeforeEach
    void setUp() {
        user = new Utilisateur("TestUser");
        mp = new ModeProgress(user);
    }

    @Test
    void testCreerUtilisateurNew() {
        ModeProgress mp2 = new ModeProgress();
        mp2.creerUtilisateur("NewUser");
        assertEquals("NewUser", mp2.getPseudo());
    }

    @Test
    void testSaveAndLoadUtilisateur() throws Exception {
        mp.saveUtilisateur();
        ModeProgress mp2 = new ModeProgress();
        mp2.chargerUtilisateur("TestUser");
        assertEquals("TestUser", mp2.getPseudo());
    }

    @Test
    void testCreerLabyrintheInitialisation() {
        ModeProgress m = new ModeProgress(user);
        m.creerLabyrinthe(10, 10, 0.2, 0, 0, false);
        assertNotNull(m.getLabyrinthe());
        assertNotNull(m.getLabyView());
        assertNotNull(m.getLabyControleur());
    }

    @Test
    void testGetPseudo() {
        assertEquals("TestUser", mp.getPseudo());
    }

    @Test
    void testSetChallengeScore() {
        mp.setChallengeScore(1, 1, 50);
        assertEquals(50, mp.getScore(1, 1));
    }

}
