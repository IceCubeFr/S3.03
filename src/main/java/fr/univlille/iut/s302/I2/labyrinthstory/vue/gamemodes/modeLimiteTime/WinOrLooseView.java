package fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLimiteTime;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.Duration;

public class WinOrLooseView extends Stage {

    private final BorderPane conteneurPrincipal;
    public WinOrLooseView(boolean isLoose, int timeRemaining){
        conteneurPrincipal = new BorderPane();

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        content.setSpacing(20);
        content.setPadding(MenuView.BIGGER_PADDING);

        Label title;
        if(isLoose){
            title=new Label("Défaite...");
        }else{
            title=new Label("Victoire !");
        }
        title.setFont(MenuView.TITLE_FONT);

        HBox containWinLoose = new HBox();
        containWinLoose.setAlignment(Pos.CENTER);
        containWinLoose.setSpacing(20);
        Label winLoose =new Label(isLoose ?   "tu as perdu ... réesaye !" : "tu as gagné.e avec " + timeRemaining + " secondes restants !!!") ;

        containWinLoose.getChildren().addAll(winLoose);
        content.getChildren().addAll(title, containWinLoose);
        content.setAlignment(Pos.CENTER);
        conteneurPrincipal.setCenter(content);

        this.setScene(new Scene(conteneurPrincipal, 600, 500));
        this.setTitle("MAIS NAN");
        this.show();
        Timeline temps = new Timeline(new KeyFrame(Duration.seconds(3), event -> {
            this.close();
        }));
        temps.setCycleCount(1);
        temps.play();
    }

}
