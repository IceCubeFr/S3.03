package fr.univlille.iut.s302.I2.labyrinthstory;


import fr.univlille.iut.s302.I2.labyrinthstory.controleur.*;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;
import javafx.stage.Stage;
import javafx.application.Application;

public class App extends Application {

    public void start(Stage primaryStage) {
        Menu menu = new Menu();
        MenuControleur mc = new MenuControleur(menu, MenuView.INSTANCE);
        MenuView.INSTANCE.setControleur(mc);
        ModeLibre ml = new ModeLibre();
        ModeProgress mp = new ModeProgress();
        ModeLimiteTime lt = new ModeLimiteTime();
        menu.addGameMode(ml, () -> {
            ModeLibreView mlv = new ModeLibreView();
            ModeLibreControleur mlc = new ModeLibreControleur(ml, mlv);
            mlv.setControleur(mlc);
        });
        menu.addGameMode(mp, () -> {
            ChoisirUtilisateurView cuv = new ChoisirUtilisateurView();
            ChoisirUtilisateurControleur cuc = new ChoisirUtilisateurControleur(mp, cuv);
            cuv.setControleur(cuc);
        });
        menu.addGameMode(lt,() ->{
            ModeLimiteTimeView ltv = new ModeLimiteTimeView();
            ModeLimiteTimeControleur ltc = new ModeLimiteTimeControleur(lt,ltv);
            ltv.setControleur(ltc);
        });
        ModeLibre ml2 = new ModeLibre();
        menu.addGameMode(ml2, () -> {
            ModeLibreView mlv = new ModeLibreView();
            ModeLibreControleur mlc = new ModeLibreControleur(ml2, mlv);
            mlv.setControleur(mlc);
        });
        MenuView.INSTANCE.showMenu();
    }

    public static void main(String[] args){
        launch(args);
    }
}
