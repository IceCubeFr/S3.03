package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Bind;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.input.KeyCode;

import java.io.FileNotFoundException;
import java.util.Map;

public interface LabyrintheObserver {
    public void updateLabyrinthe(Labyrinthe l) throws FileNotFoundException;
    public void updateDeplacement(Labyrinthe l);
    public void setControleur(LabyrintheControleur controleur);
    public void updateBinds();
    public void paintLaby();
    public void close();
}
