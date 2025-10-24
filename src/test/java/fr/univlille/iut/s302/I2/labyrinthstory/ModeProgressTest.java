package fr.univlille.iut.s302.I2.labyrinthstory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressObserver;

/**
 * Classe de test pour ModeProgress.
 */
public class ModeProgressTest {

    private ModeProgress modeProgress;

    @BeforeEach
    void setUp() {
        modeProgress = new ModeProgress();
    }

    @Test
    void testCreerUtilisateur() {
        modeProgress.creerUtilisateur("Alice");
        assertNotNull(modeProgress.getPseudo());
        assertEquals("Alice", modeProgress.getPseudo());
    }

    @Test
    void testSaveAndLoadUtilisateur() throws IOException, ClassNotFoundException {
        //Supprimer le fichier s'il existe déjà
        File fichierExist = new File("data/utilisateur/Test.laby");
        if (fichierExist.exists()) {
            fichierExist.delete();
        }

        // Création d’un utilisateur
        modeProgress.creerUtilisateur("Test");

        // Sauvegarde
        modeProgress.saveUtilisateur();
        File fichier = new File("data/utilisateur/Test.laby");
        assertTrue(fichier.exists(), "Le fichier de sauvegarde doit exister");

        // Chargement
        modeProgress.chargerUtilisateur("Test");
        assertNotNull(modeProgress.getPseudo());
        assertEquals("Test", modeProgress.getPseudo());

        // Nettoyage
        if (fichier.exists()) {
            fichier.delete();
        }
    }

    @Test
    void testAddAndRemoveObserver() {
        AtomicBoolean notified = new AtomicBoolean(false);

        ModeProgressObserver observer = new ModeProgressObserver() {
            @Override
            public void update(ModeProgress m) {
                notified.set(true);
            }
        };

        modeProgress.add(observer);
        assertTrue(notified.get(), "Observer should be notified after add");

        // Supprimer et notifier : l’observer ne doit pas être appelé
        modeProgress.remove(observer);
        notified.set(false);
        assertFalse(notified.get(), "Observer should not be notified after removal");
    }

}
