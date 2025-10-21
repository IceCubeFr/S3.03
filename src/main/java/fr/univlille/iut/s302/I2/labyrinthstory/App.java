package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;
import javafx.stage.Stage;
import javafx.application.Application;

public class App extends Application {

    public void start(Stage primaryStage) {
        MenuView mv = new MenuView();
    }

    public static void main(String[] args){
        launch(args);
    }
}
