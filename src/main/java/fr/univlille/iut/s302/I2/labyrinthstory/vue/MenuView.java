package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.stage.Stage;
import javafx.scene.control.TextField;

import java.io.FileInputStream;
import java.util.List;

public class MenuView extends Stage {

    protected BorderPane conteneurPrincipal;

    private void setButtonStyle(Button b, String path) {
        try {
            Image img = new Image(path);
            BackgroundImage bgImage = new BackgroundImage(
                    img,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.DEFAULT,
                    new BackgroundSize(
                            BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true
                    )
            );
            BackgroundFill roundedMask = new BackgroundFill(
                    Color.rgb(0, 0, 0, 0.7),
                    new CornerRadii(30),
                    Insets.EMPTY
            );
            b.setBackground(new Background(List.of(roundedMask), List.of(bgImage)));
            b.setStyle(b.getStyle() + "-fx-border-color: black; -fx-border-radius: 20px; -fx-border-width: 3px;");
        } catch(Exception e) {
            b.setStyle("-fx-background-color: red;");
        }

    }

    public MenuView() {
        conteneurPrincipal = new BorderPane();
        HBox header = new HBox();
        HBox.setHgrow(header, Priority.ALWAYS);
        header.setStyle("-fx-background-color: lightgray;");
        Region leftSpace = new Region();
        HBox.setHgrow(leftSpace, Priority.ALWAYS);
        Region rightSpace = new Region();
        HBox.setHgrow(rightSpace, Priority.ALWAYS);
        Label title = new Label("Une histoire de Labyrinthes");
        title.setPadding(new Insets(10));
        header.getChildren().addAll(leftSpace, title,  rightSpace);

        HBox content = new HBox();
        HBox.setHgrow(content, Priority.ALWAYS);
        VBox.setVgrow(content, Priority.ALWAYS);
        Button libreButton = new Button("Mode libre");
        libreButton.setPadding(new Insets(400, 10, 10, 10));
        HBox.setHgrow(libreButton, Priority.ALWAYS);
        libreButton.setMinWidth(400);
        setButtonStyle(libreButton, "file:img/plan_de_travail.png");
        HBox.setHgrow(libreButton, Priority.ALWAYS);
        VBox.setVgrow(libreButton, Priority.ALWAYS);
        libreButton.setOnAction(e -> {
            ModeLibre ml = new ModeLibre();
            ModeLibreView mlv = new ModeLibreView();
            ModeLibreControleur mlc = new ModeLibreControleur(ml,mlv);
        });
        Button progressButton = new Button("Mode progression");
        HBox.setHgrow(progressButton, Priority.ALWAYS);
        VBox.setVgrow(progressButton, Priority.ALWAYS);
        progressButton.setOnAction(e -> {
            ModeProgress mp = new ModeProgress();
            ChoisirUtilisateurView cuv = new ChoisirUtilisateurView();
            ChoisirUtilisateurControleur cuc = new ChoisirUtilisateurControleur(mp,cuv);
        });

        content.getChildren().addAll(libreButton,progressButton);

        conteneurPrincipal.setTop(header);
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal));
        this.setTitle("Menu");
        this.show();
    }
}
