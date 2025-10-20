package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import javafx.stage.Stage;
import javafx.application.Application;

public class App extends Application {

    public void start(Stage primaryStage) {
        Labyrinthe labyrinth = new Labyrinthe(10,10,true);
        LabyView labyView = new LabyView();
        labyrinth.add(labyView);
        labyrinth.setTestLabyrinthe();
        LabyrintheControleur labyControleur = new LabyrintheControleur(labyrinth,labyView);
    }

    public static void main(String[] args){
        launch(args);
    }
}
