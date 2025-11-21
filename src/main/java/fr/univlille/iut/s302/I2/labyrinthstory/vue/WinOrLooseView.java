package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import static java.lang.Thread.sleep;

public class WinOrLooseView extends Stage {

    private final BorderPane conteneurPrincipal;
    public WinOrLooseView(boolean isWin, int timeRemaining){
        conteneurPrincipal = new BorderPane();
        HBox header = MenuView.getHeader(this);
        conteneurPrincipal.setTop(header);

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label title;
        if(isWin){
            title=new Label("Victoire !");
        }else{
            title=new Label("Défaite...");
        }
        title.setFont(new Font(20));

        HBox containWinLoose = new HBox();
        containWinLoose.setAlignment(Pos.CENTER);
        containWinLoose.setSpacing(20);
        Label winLoose =new Label(isWin ? "tu as gagné.e avec " + timeRemaining + " restants !!!" : "tu as perdu ... réesaye !") ;

        containWinLoose.getChildren().add(winLoose);
        try {
            sleep(3000);
        }catch (Exception e ){
            e = new Exception();
            System.out.println(e.getMessage());
        }
        this.setScene(new Scene(conteneurPrincipal));
        this.setFullScreen(true);
        this.setResizable(false);
        this.setTitle("MAIS NAN");
        this.show();

        this.close();
    }

}
