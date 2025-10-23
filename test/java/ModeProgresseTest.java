package fr.univlille.iut.s302.I2.labyrinthstory.controleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;

import org.junit.Test;

import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;


public class ModeProgresseTest {

    public static void main(String[] args) {
        ModeProgresseTest test = new ModeProgresseTest();
        test.testCreerUtilisateur();
        test.testChargerUtilisateur();
        test.testSaveUtilisateur();
    }

    @Test
    public void testCreerUtilisateur() {
        ModeProgress modeProgress = new ModeProgress();
        String nomUtilisateur = "TestUser";
        modeProgress.creerUtilisateur(nomUtilisateur);
        assertEquals(nomUtilisateur, modeProgress.getPseudo());
    }

    @Test
    public void testChargerUtilisateur() {
        ModeProgress modeProgress = new ModeProgress();
        String nomUtilisateur = "TestUser";
        modeProgress.creerUtilisateur(nomUtilisateur);
        try {
            modeProgress.saveUtilisateur(modeProgress.utilisateur);
            modeProgress.chargerUtilisateur(nomUtilisateur);
            assertEquals(nomUtilisateur, modeProgress.getPseudo());
        } catch (IOException | ClassNotFoundException e) {
            fail("Exception during loading user: " + e.getMessage());
        }
    }

    @Test
    public void testSaveUtilisateur() {
        ModeProgress modeProgress = new ModeProgress();
        String nomUtilisateur = "TestUser";
        modeProgress.creerUtilisateur(nomUtilisateur);
        try {
            modeProgress.saveUtilisateur(modeProgress.utilisateur);
        } catch (IOException e) {
            fail("Exception during saving user: " + e.getMessage());
        }
    }
}
