package fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.labyrinthe.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;

import java.io.FileNotFoundException;

public interface LabyrintheObserver {
    public void updateLabyrinthe(Labyrinthe l) throws FileNotFoundException;
    public void updateDeplacement(Labyrinthe l);
    public void setControleur(LabyrintheControleur controleur);
    public void updateBinds();
    public void paintLaby();
    public void close();
}
