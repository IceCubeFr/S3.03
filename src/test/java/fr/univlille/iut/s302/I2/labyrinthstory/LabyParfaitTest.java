package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LabyParfaitTest {

    @Test
    void testInit() {
        LabyParfait gen = new LabyParfait();
        Labyrinthe laby = new Labyrinthe(5, 5, false, null, 0, 0, new ArrayList<>());

        gen.init(laby);


        // Entrée
        assertEquals(2, laby.getEntree().getX());
        assertEquals(0, laby.getEntree().getY());
        assertFalse(laby.getEntree().isMur());

        // Sortie
        Cellule sortie = laby.getSortie();
        assertEquals(4, sortie.getX());
        assertEquals(4, sortie.getY());
        assertFalse(sortie.isMur());
    }

    @Test
    void testGenerateCreatesValidLabyrinthe() {
        LabyParfait gen = new LabyParfait();

        Labyrinthe laby = gen.generate(0.5, 6, 6, false, null, 0, 0, new ArrayList<>());

        assertNotNull(laby);
        assertEquals(6, laby.getHeight());
        assertEquals(6, laby.getWidth());
        assertEquals(50, laby.getPourcentage());
        assertNotNull(laby.getEntree());
        assertNotNull(laby.getSortie());
    }

    @Test
    void testEstBordure() {
        LabyParfait gen = new LabyParfait();
        Labyrinthe laby = new Labyrinthe(5, 5, false, null, 0, 0, new ArrayList<>());
        gen.init(laby);

        assertTrue(gen.estBordure(laby, laby.getCellule(0, 2)));  // Haut
        assertTrue(gen.estBordure(laby, laby.getCellule(4, 3)));  // Bas
        assertTrue(gen.estBordure(laby, laby.getCellule(3, 0)));  // Gauche
        assertTrue(gen.estBordure(laby, laby.getCellule(2, 4)));  // Droite

        // La sortie n'est jamais considérée bordure
        assertFalse(gen.estBordure(laby, laby.getSortie()));

        // Une cellule interne n’est pas bordure
        assertFalse(gen.estBordure(laby, laby.getCellule(2, 2)));
    }

    @Test
    void testListeVoisins() {
        LabyParfait gen = new LabyParfait();
        Labyrinthe laby = new Labyrinthe(5, 5, false, null, 0, 0, new ArrayList<>());
        gen.init(laby);

        Cellule c = laby.getCellule(2,2);
        ArrayList<Cellule> visited = new ArrayList<>();
        visited.add(c);

        ArrayList<Cellule> voisins = gen.listeVoisins(c, laby, visited);

        // Doit avoir 4 voisins dans un carré central
        assertEquals(4, voisins.size());
        // Aucun voisin ne doit être le centre
        assertFalse(voisins.contains(c));
    }

    @Test
    void testListeVoisinsWithVisitedCells() {
        LabyParfait gen = new LabyParfait();
        Labyrinthe laby = new Labyrinthe(5, 5, false, null, 0, 0, new ArrayList<>());
        gen.init(laby);

        Cellule c = laby.getCellule(1,1);

        ArrayList<Cellule> visited = new ArrayList<>();
        visited.add(laby.getCellule(1, 2)); // On marque un voisin comme déjà visité

        ArrayList<Cellule> voisins = gen.listeVoisins(c, laby, visited);

        // Le voisin déjà visité ne doit pas être inclus
        assertFalse(voisins.contains(laby.getCellule(1,2)));

        // Les autres doivent être présents
        assertEquals(3, voisins.size());
    }

    @Test
    void testTropVoisins() {
        LabyParfait gen = new LabyParfait();

        Cellule c1 = new Cellule(0,0,false);
        Cellule c2 = new Cellule(0,1,false);
        Cellule c3 = new Cellule(1,0,false);
        Cellule c4 = new Cellule(1,1,false);

        Cellule[] voisins = {c1, c2, c3, c4};

        ArrayList<Cellule> visited = new ArrayList<>();
        visited.add(c1);
        visited.add(c2);

        assertTrue(gen.tropVoisins(voisins, visited));

        visited = new ArrayList<>();
        visited.add(c1);

        assertFalse(gen.tropVoisins(voisins, visited));
    }
}
