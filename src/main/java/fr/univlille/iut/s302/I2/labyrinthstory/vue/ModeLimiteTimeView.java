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

public class ModeLimiteTimeView extends Stage implements LabyrintheObserver {

    private LabyrintheControleur controleur;
    private BorderPane conteneurPrincipal;
    private GridPane dessin;
    private Rectangle[][] labyrinth;

    private Label timeLabel;
    private Timeline timeline;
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

        // Timer
        timeLabel = new Label("Temps restant : 0s");
        timeLabel.setFont(new Font(16));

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
            startTimer();
        });

        // GridPane labyrinthe
        dessin = new GridPane();
        dessin.setAlignment(Pos.CENTER);

        content.getChildren().addAll(title, diffBox, creerButton, timeLabel, dessin);
        conteneurPrincipal.setCenter(content);

        this.setScene(new Scene(conteneurPrincipal, 800, 600));
        this.setResizable(false);
        this.setTitle("Mode Limite de Temps");
        this.show();
    }

    // -----------------------------
    // TIMER
    // -----------------------------
    private void startTimer() {
        if (timeline != null) timeline.stop();

        timer = controleur.getModele().getTempsRestant();
        updateTimer(timer);

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    controleur.tick();
                    updateTimer(controleur.getModele().getTempsRestant());
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void stopTimer() {
        if (timeline != null) timeline.stop();
    }

    public void updateTimer(int tempsRestant) {
        timeLabel.setText("Temps restant : " + tempsRestant + "s");
    }

    // -----------------------------
    // LabyrintheObserver
    // -----------------------------
    @Override
    public void updateLabyrinthe(Labyrinthe l) {
        paintLaby();
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {
        // Repaint joueur et ancienne position
        int xVar = l.getPosX() - posX;
        int yVar = l.getPosY() - posY;

        posX = l.getPosX();
        posY = l.getPosY();

        labyrinth[posX][posY].setFill(Color.BLUE);

        // Repeindre l’ancienne cellule
        int oldX = posX - xVar;
        int oldY = posY - yVar;
        if (oldX >= 0 && oldY >= 0 && oldX < labyrinth.length && oldY < labyrinth[0].length) {
            labyrinth[oldX][oldY].setFill(getCellColor(oldX, oldY, l));
        }

        // Vérifier si joueur a atteint la sortie
        if (l.getSortie().equals(new Cellule(posX, posY, false))) {
            controleur.getModele().finExec(0, 0, 0);
            stopTimer();
        }
    }


    @Override
    public void setControleur(LabyrintheControleur c) {
        this.controleur = c;
    }

    @Override
    public void paintLaby() {
        Labyrinthe l = controleur.getModele().getLabyrinthe();
        labyrinth = new Rectangle[l.getHeight()][l.getWidth()];
        dessin.getChildren().clear();

        for (int i = 0; i < l.getHeight(); i++) {
            for (int j = 0; j < l.getWidth(); j++) {
                labyrinth[i][j] = new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, getCellColor(i, j, l));
                dessin.add(labyrinth[i][j], j, i);
            }
        }

        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
    }

    private Color getCellColor(int x, int y, Labyrinthe l) {
        if (l.getCellule(x, y).isMur()) return Color.BLACK;
        if (l.getCellule(x, y).equals(l.getEntree())) return Color.TURQUOISE;
        if (l.getCellule(x, y).equals(l.getSortie())) return Color.PURPLE;
        return Color.WHITE;
    }

    @Override
    public void close() {
        super.close();
        stopTimer();
    }
}
