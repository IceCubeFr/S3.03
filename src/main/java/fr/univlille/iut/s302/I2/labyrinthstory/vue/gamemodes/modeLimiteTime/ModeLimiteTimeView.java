package fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLimiteTime;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeLimiteTime.ModeLimiteTimeControleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLimiteTime.Difficulty;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.musics.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;


public class ModeLimiteTimeView extends Stage{

    private ModeLimiteTimeControleur controleur;
    private BorderPane conteneurPrincipal;
    private GridPane dessin;
    private Rectangle[][] labyrinth;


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
        content.setPadding(MenuView.BIGGER_PADDING);

        Label title = new Label("Mode Limite de Temps");
        title.setFont(MenuView.TITLE_FONT);


        // Difficulté
        VBox diffBox = new VBox();
        diffBox.setAlignment(Pos.CENTER);
        diffBox.setSpacing(10);
        Label diffLabel = new Label("Difficulté");
        diffLabel.setFont(MenuView.DESCRIPTION_FONT);
        difficulteCombo = new ComboBox<>();
        difficulteCombo.getItems().addAll("Facile", "Moyen", "Difficile");
        difficulteCombo.setValue("Facile");
        difficulteCombo.setPadding(MenuView.DEFAULT_PADDING);
        difficulteCombo.setMinWidth(300);
        ModeLibreView.setButtonStyle(difficulteCombo);
        diffBox.getChildren().addAll(diffLabel, difficulteCombo);

        // Bouton créer labyrinthe
        Button creerButton = new Button("Créer Labyrinthe");
        ModeLibreView.setButtonStyle(creerButton);
        creerButton.setPadding(MenuView.BIGGER_PADDING);
        creerButton.setOnAction(e -> {
            if (controleur == null) return;

            // Appliquer la difficulté choisie
            String choix = difficulteCombo.getValue();
            switch (choix) {
                case "Facile" -> controleur.appliquerDifficulte(Difficulty.FACILE);
                case "Moyen" -> controleur.appliquerDifficulte(Difficulty.MOYEN);
                case "Difficile" -> controleur.appliquerDifficulte(Difficulty.DIFFICILE);
            }
            controleur.creerLabyrinthe();
            launchLevel();
            this.close();
            MenuView.INSTANCE.close();
        });
        content.setAlignment(Pos.CENTER);
        content.getChildren().addAll(title, diffBox, creerButton);
        conteneurPrincipal.setCenter(content);

        this.setScene(new Scene(conteneurPrincipal, 800, 400));
        this.setResizable(false);
        this.setTitle("Mode Limite de Temps");
        this.show();
    }
    public void setControleur(ModeLimiteTimeControleur c) {
        this.controleur =  c;
    }


    private void launchLevel() {
        MenuView.INSTANCE.close();
        AudioPlayer.stopAllSounds();
        AudioPlayer menu = new AudioPlayer("src/main/resources/sound/Progress");
        menu.playLoop();
    }
}
