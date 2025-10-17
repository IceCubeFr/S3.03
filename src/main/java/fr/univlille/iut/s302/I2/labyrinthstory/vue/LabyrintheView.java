package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControler;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LabyrintheView extends Canvas implements LabyrintheObserver {
    LabyrintheControler lc;
    protected HBox conteneurPrincipal;
    protected Rectangle[][] cases;
    protected GridPane dessin;

    @Override
    public void update(Labyrinthe l) {
        paint(l);
    }
    public void paint(Labyrinthe l) {
        for(int i = 0; i < l.getLength(); i++) {
            for(int j = 0; j < l.getWidth(); j++) {
                if(l.getWalls().contains(new Cellule(i, j))) {

                }
            }
        }
    }
}
