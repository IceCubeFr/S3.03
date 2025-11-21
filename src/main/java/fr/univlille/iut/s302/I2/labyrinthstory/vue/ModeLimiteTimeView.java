package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLimiteTimeControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ModeLimiteTimeView extends Stage{

    private ModeLimiteTimeControleur controleur;
    private BorderPane conteneurPrincipal;
    private GridPane dessin;
    private Rectangle[][] labyrinth;

    private final static int TAILLE_PIXEL = 20;
    private int posX;
    private int posY;

    private ComboBox<String> difficulteCombo;

    public ModeLimiteTimeView() {
        conteneurPrincipal = new BorderPane();

        // Header
        HBox header = MenuView.getHeader(this);
        conteneurPrincipal.setTop(header);

        // Centre
        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        content.setSpacing(15);
        content.setPadding(new Insets(20));

        Label title = new Label("Mode Limite de Temps");
        title.setFont(new Font(20));


        // Difficulté
        HBox diffBox = new HBox();
        diffBox.setAlignment(Pos.CENTER);
        diffBox.setSpacing(10);
        Label diffLabel = new Label("Difficulté : ");
        difficulteCombo = new ComboBox<>();
        difficulteCombo.getItems().addAll("Facile", "Moyen", "Difficile");
        difficulteCombo.setValue("Facile");
        diffBox.getChildren().addAll(diffLabel, difficulteCombo);

        // Bouton créer labyrinthe
        Button creerButton = new Button("Créer Labyrinthe");
        creerButton.setOnAction(e -> {
            if (controleur == null) return;

            // Appliquer la difficulté choisie
            String choix = difficulteCombo.getValue();
            switch (choix) {
                case "Facile" -> controleur.appliquerDifficulte(DifficultyStrategies.FACILE());
                case "Moyen" -> controleur.appliquerDifficulte(DifficultyStrategies.MOYEN());
                case "Difficile" -> controleur.appliquerDifficulte(DifficultyStrategies.DIFFICILE());
            }
            controleur.creerLabyrinthe();
            this.close();
            MenuView.INSTANCE.close();
        });

        // GridPane labyrinthe
        dessin = new GridPane();
        dessin.setAlignment(Pos.CENTER);

        content.getChildren().addAll(title, diffBox, creerButton, dessin);
        conteneurPrincipal.setCenter(content);

        this.setScene(new Scene(conteneurPrincipal, 800, 600));
        this.setResizable(false);
        this.setTitle("Mode Limite de Temps");
        this.show();
    }

    public void setControleur(ModeLimiteTimeControleur c) {
        this.controleur =  c;
    }

}
