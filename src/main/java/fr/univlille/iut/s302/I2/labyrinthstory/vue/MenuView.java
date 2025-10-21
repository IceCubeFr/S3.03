package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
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

public class MenuView extends Stage {

    protected BorderPane conteneurPrincipal;

    private void setButtonStyle(Button b, String path) {
        try {
            Image img = new Image(path);
            BackgroundImage bgImage = new BackgroundImage(
                    img,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(
                            BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true
                    )
            );
            b.setBackground(new Background(bgImage));
            b.setStyle(b.getStyle() + "-fx-border-color: black; -fx-border-radius: 10px; -fx-border-width: 3px;");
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
        ImageView libreButton = new ImageView(new Image(""));
        libreButton.setFitWidth(200);
        libreButton.setFitHeight(200);
        libreButton.setPreserveRatio(true);
        libreButton.setOnMouseClicked(e -> {
            Labyrinthe labyrinth = new Labyrinthe(10,10,true);
            LabyView labyView = new LabyView();
            labyrinth.add(labyView);
            labyrinth.setTestLabyrinthe();
            LabyrintheControleur labyControleur = new LabyrintheControleur(labyrinth,labyView);
        });
        libreButton.setOnMouseEntered(e -> libreButton.setOpacity(0.8));
        libreButton.setOnMouseExited(e -> libreButton.setOpacity(1.0));
        libreButton.setStyle("-fx-cursor: hand;");
        Button progressButton = new Button("Mode progression");
        HBox.setHgrow(progressButton, Priority.ALWAYS);
        VBox.setVgrow(progressButton, Priority.ALWAYS);

        content.getChildren().addAll(libreButton, progressButton);

        conteneurPrincipal.setTop(header);
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal));
        this.setTitle("Menu");
        this.show();
    }
}
