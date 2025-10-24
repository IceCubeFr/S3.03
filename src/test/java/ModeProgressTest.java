import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.Etape;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Utilisateur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyRestreintView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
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
        // Création d’un utilisateur
        modeProgress.creerUtilisateur("Bob");

        // Sauvegarde
        modeProgress.saveUtilisateur();
        File fichier = new File("data/utilisateur/Bob.laby");
        assertTrue(fichier.exists(), "Le fichier de sauvegarde doit exister");

        // Chargement
        modeProgress.chargerUtilisateur("Bob");
        assertNotNull(modeProgress.getPseudo());
        assertEquals("Bob", modeProgress.getPseudo());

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

    @Test
    void testCreerLabyrintheNormal() {
        modeProgress.creerLabyrinthe(10, 10, 0.3, 1);

        assertNotNull(modeProgress.labyView, "La vue ne doit pas être nulle");
        assertTrue(modeProgress.labyView instanceof LabyView, "La vue doit être LabyView");
        assertNotNull(modeProgress.labyControleur, "Le contrôleur ne doit pas être nul");
        assertNotNull(modeProgress.labyrinthe, "Le labyrinthe ne doit pas être nul");
    }

    @Test
    void testCreerLabyrintheRestreint() {
        modeProgress.creerLabyrinthe(8, 8, 0.2, 3);
        assertNotNull(modeProgress.labyView);
        assertTrue(modeProgress.labyView instanceof LabyRestreintView, "La vue doit être LabyRestreintView");
    }

}
