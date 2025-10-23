package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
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
                    BackgroundPosition.CENTER,
                    new BackgroundSize(
                            BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true
                    )
            );
            b.setBackground(new Background(bgImage));
            ColorAdjust hoverEffect = new ColorAdjust();
            hoverEffect.setBrightness(-0.3);
            b.setEffect(hoverEffect);
            b.setOnMouseEntered(e -> {b.setEffect(null);});
            b.setOnMouseExited(e -> {b.setEffect(hoverEffect);});
            b.setStyle(b.getStyle() + "-fx-text-fill: white; -fx-font-size: 20px;");
            b.setPadding(new Insets(400, 10, 10, 10));
            b.setMinWidth(400);
            HBox.setHgrow(b, Priority.ALWAYS);
            VBox.setVgrow(b, Priority.ALWAYS);
        } catch(Exception e) {
            b.setStyle("-fx-background-color: red;");
        }

    }

    public static HBox getHeader(Stage stg) {
        HBox header = new HBox();
        HBox.setHgrow(header, Priority.ALWAYS);
        header.setStyle("-fx-background-color: lightgray;");
        HBox homeBox = new HBox();
        ImageView home = new ImageView(new Image("file:img/home.png", 20, 20, true, true));
        homeBox.setOnMouseClicked(e -> {
            stg.close();
            MenuView mv = new MenuView();
        });
        homeBox.setAlignment(Pos.CENTER);
        homeBox.setPadding(new Insets(10));
        homeBox.getChildren().add(home);
        Region leftSpace = new Region();
        HBox.setHgrow(leftSpace, Priority.ALWAYS);
        Region rightSpace = new Region();
        HBox.setHgrow(rightSpace, Priority.ALWAYS);
        Label title = new Label("Une histoire de Labyrinthes");
        title.setPadding(new Insets(10));
        header.getChildren().addAll(homeBox, leftSpace, title,  rightSpace);
        return header;
    }

    public MenuView() {
        conteneurPrincipal = new BorderPane();
        HBox header = getHeader(this);

        HBox content = new HBox();
        HBox.setHgrow(content, Priority.ALWAYS);
        VBox.setVgrow(content, Priority.ALWAYS);
        Button libreButton = new Button("Mode libre");
        setButtonStyle(libreButton, "file:img/plan_de_travail.png");
        libreButton.setOnAction(e -> {
            ModeLibre ml = new ModeLibre();
            ModeLibreView mlv = new ModeLibreView();
            ModeLibreControleur mlc = new ModeLibreControleur(ml,mlv);
            this.close();
        });
        Button progressButton = new Button("Mode progression");
        setButtonStyle(progressButton, "file:img/foret.png");
        HBox.setHgrow(progressButton, Priority.ALWAYS);
        VBox.setVgrow(progressButton, Priority.ALWAYS);
        progressButton.setOnAction(e -> {
            ModeProgress mp = new ModeProgress();
            ChoisirUtilisateurView cuv = new ChoisirUtilisateurView();
            ChoisirUtilisateurControleur cuc = new ChoisirUtilisateurControleur(mp,cuv);
            this.close();
        });

        content.getChildren().addAll(libreButton,progressButton);

        conteneurPrincipal.setTop(header);
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal));
        this.setResizable(false);
        this.setTitle("Menu");
        this.show();
    }
}
