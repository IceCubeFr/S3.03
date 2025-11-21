package fr.univlille.iut.s302.I2.labyrinthstory;


import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.utilisateurManager.Utilisateur;
import org.junit.jupiter.api.*;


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
    void testGetPseudo() {
        assertEquals("TestUser", mp.getPseudo());
    }

}
