package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import javafx.stage.Stage;
import javafx.application.Application;

public class App extends Application {

    public void start(Stage primaryStage) {
        MenuView menuView = new MenuView();
    }

    public static void main(String[] args){
        launch(args);
    }
}
