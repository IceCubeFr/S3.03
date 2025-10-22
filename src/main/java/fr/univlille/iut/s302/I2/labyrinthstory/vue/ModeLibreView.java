package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ModeLibreView extends Stage {
    protected ModeLibreControleur controleur;
    protected BorderPane conteneurPrincipal;

    public ModeLibreView() {
        conteneurPrincipal = new BorderPane();
        HBox header = MenuView.getHeader();
        conteneurPrincipal.setTop(header);

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(10));

        HBox retour = new HBox();
        retour.setAlignment(Pos.TOP_CENTER);
        Button retourButton = new Button("Retour au menu principal");
        retourButton.setOnAction(e -> {this.close();});
        retourButton.setPadding(new Insets(10,100,10,100));
        setReturnButtonStyle(retourButton);
        retour.getChildren().add(retourButton);

        VBox form = new VBox();

        Label title = new Label("ModeLibre - Création de labyrinthe");
        title.setFont(new Font(24));
        Label desc = new Label("Entrez les paramètres de votre labyrinthe !");

        HBox height = new HBox();
        height.setAlignment(Pos.CENTER);
        height.setPadding(new Insets(10));
        Label heightText = new Label("Hauteur : ");
        Spinner<Integer> spinnerHeight = new Spinner<>(10,200,10);
        height.getChildren().addAll(heightText, spinnerHeight);

        HBox width = new HBox();
        width.setAlignment(Pos.CENTER);
        width.setPadding(new Insets(10));
        Label widthText = new Label("Width : ");
        Spinner<Integer> spinnerWidth = new Spinner<>(10,200,10);
        width.getChildren().addAll(widthText, spinnerWidth);

        HBox walls = new HBox();
        walls.setAlignment(Pos.CENTER);
        walls.setPadding(new Insets(10));
        Label wallsText = new Label("Murs (%) : ");
        Slider sliderPourcentage = new Slider(0.0,1.0,0.5);
        Label indication = new Label("50 %");
        sliderPourcentage.valueProperty().addListener((observable, oldValue, newValue) -> {
            indication.setText(String.format("%.0f", sliderPourcentage.getValue() * 100) + " %");
        });
        walls.getChildren().addAll(wallsText,  sliderPourcentage, indication);
        Button buttonCreerLaby = new Button("Creer labyrinthe");
        form.getChildren().addAll(title, desc, height, width,  walls, buttonCreerLaby);
        content.getChildren().addAll(retour, form);

        buttonCreerLaby.setOnAction(e -> {
            controleur.creerLabyrinth(spinnerHeight.getValue(),spinnerWidth.getValue(),sliderPourcentage.getValue());
            this.close();
        });

        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(100));
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal,600,700));
        this.setResizable(false);
        this.setTitle("Mode Libre");
        this.show();
    }

    public void setReturnButtonStyle(Button b) {
        b.setStyle("-fx-background-color: lightgrey;" +
                "-fx-background-radius: 10px;" +
                "-fx-text-fill: black;");
        ColorAdjust hoverEffect = new ColorAdjust();
        hoverEffect.setBrightness(0.3);

        b.setOnMouseEntered(event -> {
            b.setEffect(hoverEffect);
        });
        b.setOnMouseExited(event -> {
            b.setEffect(null);
        });
    }

    public void setControleur(ModeLibreControleur controleur){this.controleur=controleur;}
}
