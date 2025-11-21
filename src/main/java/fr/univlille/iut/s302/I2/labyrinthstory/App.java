package fr.univlille.iut.s302.I2.labyrinthstory;


import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeLibre.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeLimiteTime.ModeLimiteTimeControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.menuprincipal.MenuControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLibre.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLimiteTime.ModeLimiteTime;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLimiteTime.ModeLimiteTimeView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.utilisateurManager.ChoisirUtilisateurView;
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
        MenuView.INSTANCE.showMenu();
    }

    public static void main(String[] args){
        launch(args);
    }
}
