package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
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
        Button libreButton = new Button("Mode libre");
        this.setButtonStyle(libreButton, "file:img/plan_libre.jpg");
        HBox.setHgrow(libreButton, Priority.ALWAYS);
        VBox.setVgrow(libreButton, Priority.ALWAYS);
        libreButton.setOnAction(e -> {
            ModeLibre ml = new ModeLibre();
            ModeLibreView mlv = new ModeLibreView();
            ml.add(mlv);
            ModeLibreControleur mlc = new ModeLibreControleur(ml,mlv);
        });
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
