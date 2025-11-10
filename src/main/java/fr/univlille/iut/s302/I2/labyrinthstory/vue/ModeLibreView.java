package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.beans.EventHandler;

public class ModeLibreView extends Stage {
    protected ModeLibreControleur controleur;
    protected BorderPane conteneurPrincipal;

    public ModeLibreView() {
        conteneurPrincipal = new BorderPane();
        HBox header = MenuView.getHeader(this);
        conteneurPrincipal.setTop(header);

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(10));

        VBox form = new VBox();

        Label title = new Label("ModeLibre - Création de labyrinthe");
        title.setFont(new Font(16));
        Label desc = new Label("Entrez les paramètres de votre labyrinthe !");

        HBox height = new HBox();
        height.setAlignment(Pos.CENTER);
        height.setPadding(new Insets(10));
        Label heightText = new Label("Hauteur : ");
        Spinner<Integer> spinnerHeight = new Spinner<>();
        configSpinner(spinnerHeight, 10, 10, Labyrinthe.MAX_HEIGHT);
        height.getChildren().addAll(heightText, spinnerHeight);

        HBox width = new HBox();
        width.setAlignment(Pos.CENTER);
        width.setPadding(new Insets(10));
        Label widthText = new Label("Largeur : ");
        Spinner<Integer> spinnerWidth = new Spinner<>();
        spinnerWidth.setEditable(true);
        configSpinner(spinnerWidth, 10, 10, Labyrinthe.MAX_WIDTH);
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
        setButtonStyle(buttonCreerLaby);
        buttonCreerLaby.setPadding(new Insets(20));
        form.getChildren().addAll(title, desc, height, width,  walls, buttonCreerLaby);
        content.getChildren().add(form);

        buttonCreerLaby.setOnAction(e -> {
            controleur.creerLabyrinth(spinnerWidth.getValue(),spinnerHeight.getValue(),sliderPourcentage.getValue());
            this.close();
        });

        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(100));
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal,600,500));
        this.setResizable(false);
        this.setTitle("Mode Libre");
        this.show();
    }

    public void configSpinner(Spinner<Integer> sp, int start, int min, int max) {
        SpinnerValueFactory.IntegerSpinnerValueFactory valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(min, max, start);
        sp.setValueFactory(valueFactory);
        sp.getEditor().textProperty().addListener((obs, oldText, newText) -> {
            try {
                int value;
                if(newText.length() < 2) {
                    value = Integer.parseInt(newText);
                } else {
                    value = Integer.parseInt(newText.substring(0, 2));
                }
                if (value < valueFactory.getMin()) {
                    sp.getEditor().setText(valueFactory.getMin() + "");
                } else if (value > valueFactory.getMax()) {
                    sp.getEditor().setText(valueFactory.getMax() + "");
                }
                else {
                    valueFactory.setValue(value);
                }
            } catch (NumberFormatException e) {
                sp.getEditor().setText(oldText);
            }
        });
    }

    public static void setButtonStyle(Node b) {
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
