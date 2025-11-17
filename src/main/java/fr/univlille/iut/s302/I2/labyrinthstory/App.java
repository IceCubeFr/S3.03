package fr.univlille.iut.s302.I2.labyrinthstory;


import fr.univlille.iut.s302.I2.labyrinthstory.controleur.*;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;
import javafx.stage.Stage;
import javafx.application.Application;

public class App extends Application {

    public void start(Stage primaryStage) {
        MenuView mv = new MenuView();
        Menu menu = new Menu();
        MenuControleur mc = new MenuControleur(menu, mv);
        mv.setControleur(mc);
        ModeLibre ml = new ModeLibre();
        ModeProgress mp = new ModeProgress();
        menu.addGameMode(ml, () -> {
            ModeLibreView mlv = new ModeLibreView();
            ModeLibreControleur mlc = new ModeLibreControleur(ml, mlv);
            mlv.setControleur(mlc);
        });
        menu.addGameMode(mp, () -> {
            ModeProgressView mpv = new ModeProgressView();
            ModeProgressControleur mpc = new ModeProgressControleur(mp, mpv);
            mpv.setControleur(mpc);
        });
        mv.showMenu();
    }

    public static void main(String[] args){
        launch(args);
    }
}
