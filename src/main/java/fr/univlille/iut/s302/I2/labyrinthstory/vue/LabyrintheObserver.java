package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;

public interface LabyrintheObserver {
    public void updateLabyrinthe(Labyrinthe l);
    public void updateDeplacement(int x, int y);
}
