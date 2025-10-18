package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class LabyView extends Stage {
    LabyrintheControleur controleur;
    Rectangle[][] labyrinth;

    public LabyView(){

    }

    public void setControleur(LabyrintheControleur controleur){this.controleur=controleur;}
}
