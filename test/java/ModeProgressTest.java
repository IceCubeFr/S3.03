package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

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
        Utilisateur mockUser = mock(Utilisateur.class);
        when(mockUser.getNom()).thenReturn("Bob");
        modeProgress.utilisateur = mockUser;

        // Sauvegarde
        modeProgress.saveUtilisateur();
        File fichier = new File("data/utilisateur/Bob.laby");
        assertTrue(fichier.exists());

        // Chargement
        modeProgress.chargerUtilisateur("Bob");
        assertNotNull(modeProgress.utilisateur);
        fichier.delete(); // Nettoyage du fichier
    }

    @Test
    void testAddAndRemoveObserver() {
        ModeProgressObserver observer = mock(ModeProgressObserver.class);

        modeProgress.add(observer);
        verify(observer, times(1)).update(modeProgress);

        modeProgress.remove(observer);
        modeProgress.notifyObservers();
        verifyNoMoreInteractions(observer);
    }

    @Test
    void testCreerLabyrintheNormal() {
        Labyrinthe mockLabyrinthe = mock(Labyrinthe.class);
        LabyView mockView = mock(LabyView.class);
        LabyrintheControleur mockControleur = mock(LabyrintheControleur.class);

        // Spy pour vérifier que la méthode interne a bien créé les objets
        ModeProgress spyMode = Mockito.spy(new ModeProgress());
        doReturn(mockLabyrinthe).when(spyMode).labyrinthe = any(Labyrinthe.class);

        spyMode.creerLabyrinthe(10, 10, 0.3, 1);

        assertNotNull(spyMode.labyView);
        assertTrue(spyMode.labyView instanceof LabyView);
        assertNotNull(spyMode.labyControleur);
    }

    @Test
    void testCreerLabyrintheRestreint() {
        modeProgress.creerLabyrinthe(8, 8, 0.2, 3);
        assertNotNull(modeProgress.labyView);
        assertTrue(modeProgress.labyView instanceof LabyRestreintView);
    }

    @Test
    void testGetPseudoEtEtapes() {
        Utilisateur user = mock(Utilisateur.class);
        when(user.getNom()).thenReturn("Charlie");
        when(user.getEtapes()).thenReturn(new ArrayList<>());
        when(user.getEtapeMax()).thenReturn(5);
        modeProgress.utilisateur = user;

        assertEquals("Charlie", modeProgress.getPseudo());
        assertEquals(0, modeProgress.getEtapes().size());
        assertEquals(5, modeProgress.getEtapeMax());
    }

    @Test
    void testGetScore() {
        // Préparation d’un utilisateur avec une étape et des scores
        Etape etapeMock = mock(Etape.class);
        when(etapeMock.getScore(0)).thenReturn(42);

        ArrayList<Etape> etapes = new ArrayList<>();
        etapes.add(etapeMock);

        Utilisateur user = mock(Utilisateur.class);
        when(user.getEtapes()).thenReturn(etapes);
        modeProgress.utilisateur = user;

        assertEquals(42, modeProgress.getScore(1, 1));
    }
}
