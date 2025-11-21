package fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeProgress;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeProgress.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.Difficulty;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.Etape;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.musics.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.layout.HBox;

import java.util.ArrayList;
import java.util.List;

public class ModeProgressView extends BorderPane implements ModeProgressObserver {
    private ModeProgressControleur controleur;
    private List<Button> buttons = new ArrayList<>();
    private Label pseudoLabel;
    private HBox etapesHbox;
    private VBox challengeVbox;
    private Label facileLabel;
    private Label moyenLabel;
    private Label difficileLabel;

    private int etapeSelected = 1;
    private Font font;

    public static void setSelectedButtonStyle(Button b) {
        b.setStyle("-fx-border-width: 0;" +
                "-fx-background-color: black;" +
                "-fx-cursor: default;" +
                "-fx-text-fill: white;");
    }

    public static void setUnselectedButtonStyle(Button b) {
        b.setStyle("-fx-border-width: 0;" +
                "-fx-cursor: hand;" +
                "-fx-background-color: transparent;");
    }

    private void setDifficultyStyle(HBox diff) {
        diff.setPadding(new Insets(10, 20, 10, 20));
        diff.setSpacing(30.0);
        diff.setAlignment(Pos.CENTER_LEFT);
    }

    public ModeProgressView(){
        if(!AudioPlayer.isAudioPlaying()) {
            AudioPlayer player =  new AudioPlayer("src/main/resources/sound/Menu");
            player.playLoop();
        }
        font = new Font(20);
        this.etapeSelected = 0;
        pseudoLabel = new Label("Bienvenue N/A !");
        pseudoLabel.setPadding(new Insets(10));
        pseudoLabel.setFont(new Font(24));
        etapesHbox = new HBox();
        challengeVbox = new VBox();

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        HBox facileHbox = new HBox();
        Label facileLabelMS = new Label("Meilleur score : ");
        facileLabelMS.setFont(font);
        facileLabel = new Label("--");
        facileLabel.setFont(font);
        Button buttonFacile = new Button("Facile");
        buttonFacile.setOnAction(e ->{
            controleur.creerLabyrinth(Math.min(10*etapeSelected, Labyrinthe.MAX_WIDTH),Math.min(10*etapeSelected, Labyrinthe.MAX_HEIGHT), Difficulty.EASY.pourcentage,etapeSelected-1,0, this.etapeSelected == 3 || this.etapeSelected == 6);
            launchLevel();
        });
        ModeLibreView.setButtonStyle(buttonFacile);
        buttonFacile.setPadding(new Insets(20));
        buttonFacile.setPrefWidth(200);
        buttonFacile.setFont(font);
        Region facileRegion = new Region();
        facileRegion.setPrefWidth(300);
        facileHbox.getChildren().addAll(facileRegion,buttonFacile,facileLabelMS,facileLabel);
        setDifficultyStyle(facileHbox);

        HBox moyenHbox = new HBox();
        moyenLabel = new Label("--");
        moyenLabel.setFont(font);
        Label moyenLabelMS = new Label("Meilleur score : ");
        moyenLabelMS.setFont(font);
        Button buttonMoyen = new Button("Moyen");
        buttonMoyen.setPadding(new Insets(20));
        buttonMoyen.setPrefWidth(200);
        buttonMoyen.setFont(font);
        buttonMoyen.setOnAction(e ->{
            controleur.creerLabyrinth(Math.min(10*etapeSelected, Labyrinthe.MAX_WIDTH),Math.min(10*etapeSelected, Labyrinthe.MAX_HEIGHT), Difficulty.MEDIUM.pourcentage,etapeSelected-1, 1, this.etapeSelected == 3 || this.etapeSelected == 6);
            launchLevel();
        });
        ModeLibreView.setButtonStyle(buttonMoyen);
        Region moyenRegion = new Region();
        moyenRegion.setPrefWidth(300);
        moyenHbox.getChildren().addAll(moyenRegion,buttonMoyen,moyenLabelMS,moyenLabel);
        setDifficultyStyle(moyenHbox);

        HBox difficileHbox = new HBox();
        difficileLabel = new Label("--");
        difficileLabel.setFont(font);
        Label dificilLabelMS = new Label("Meilleur score : ");
        dificilLabelMS.setFont(font);
        Button buttonDifficile = new Button("Difficile");
        buttonDifficile.setPadding(new Insets(20));
        buttonDifficile.setPrefWidth(200);
        buttonDifficile.setFont(font);
        ModeLibreView.setButtonStyle(buttonDifficile);
        buttonDifficile.setOnAction(e ->{
            controleur.creerLabyrinth(Math.min(10*etapeSelected, Labyrinthe.MAX_WIDTH),Math.min(10*etapeSelected, Labyrinthe.MAX_HEIGHT), Difficulty.HARD.pourcentage,etapeSelected-1, 2, this.etapeSelected == 3 || this.etapeSelected == 6);
            launchLevel();
        });
        setDifficultyStyle(difficileHbox);

        etapesHbox.setSpacing(20);
        etapesHbox.setAlignment(Pos.TOP_CENTER);
        etapesHbox.setPadding(new Insets(10));
        Region difficilRegion = new Region();
        difficilRegion.setPrefWidth(300);
        difficileHbox.getChildren().addAll(difficilRegion,buttonDifficile,dificilLabelMS,difficileLabel);

        Region challengeRegion = new Region();
        challengeRegion.setPrefHeight(100);
        challengeVbox.getChildren().addAll(challengeRegion,facileHbox,moyenHbox,difficileHbox);
        challengeVbox.setSpacing(40.0);

        content.getChildren().addAll(pseudoLabel, etapesHbox,challengeVbox);
        this.setCenter(content);
        MenuView.INSTANCE.conteneurPrincipal.setCenter(this);
    }

    public void setControleur(ModeProgressControleur controleur){this.controleur=controleur;}

    public void update(ModeProgress mp){
        initEtapeButtons(mp);
    }

    public void initEtapeButtons(ModeProgress mp){
        pseudoLabel.setText("Bienvenue " + mp.getPseudo() + " !");
        int i = 0;
        for(Etape etape: mp.getEtapes()){
            int numEtape = etape.getNumEtape();
            Button b = new Button("Etape " + numEtape);
            if(numEtape > mp.getEtapeMax()+1){
                b.setDisable(true);
                setUnselectedButtonStyle(b);
            }
            this.buttons.add(b);
            b.setPadding(new Insets(10, 20, 10, 20));
            b.setPrefWidth(200);
            b.setFont(font);
            b.setOnAction(e ->{
                configureLabels(numEtape,mp);
            });
            etapesHbox.getChildren().add(b);
        }
        configureLabels(Math.min(Math.max(mp.getEtapeMax()+1, 1), mp.getEtapes().size()), mp);
    }

    private void configureLabels(int etape, ModeProgress mp) {
        etapeSelected = etape;
        facileLabel.setText(mp.getScore(etape, 1) >= 0 ? "" + mp.getScore(etape, 1) : "--");
        moyenLabel.setText(mp.getScore(etape, 2) >= 0 ? "" + mp.getScore(etape, 2) : "--");
        difficileLabel.setText(mp.getScore(etape, 3) >= 0 ? "" + mp.getScore(etape, 3) : "--");
        updateButtonStyles((Button)(etapesHbox.getChildren().get(etape-1)));
    }

    private void updateButtonStyles(Button selected) {
        for(Button button : this.buttons){
            if(button == selected) {
                setSelectedButtonStyle(button);
            } else {
                setUnselectedButtonStyle(button);
            }
        }
    }

    private void launchLevel() {
        MenuView.INSTANCE.close();
        AudioPlayer.stopAllSounds();
        AudioPlayer menu = new AudioPlayer("src/main/resources/sound/Progress");
        menu.playLoop();
    }
}

