package fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeLibre.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.LabyParfait;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.RandomGen;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.musics.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeProgress.ModeProgressView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class ModeLibreView extends BorderPane{
    protected ModeLibreControleur controleur;
    private boolean isGenRadom;

    public ModeLibreView() {
        this.isGenRadom = true;
        showMenu();
        MenuView.INSTANCE.conteneurPrincipal.setCenter(this);
    }

    public void showMenu() {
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
        Label heightText = new Label(isGenRadom ? "Hauteur : " : "Côté : ");
        Spinner<Integer> spinnerHeight = new Spinner<>();
        configSpinner(spinnerHeight, 10, 10, Labyrinthe.MAX_HEIGHT);
        height.getChildren().addAll(heightText, spinnerHeight);

        HBox width = new HBox();
        Spinner<Integer> spinnerWidth = new Spinner<>();
        HBox walls = new HBox();
        Slider sliderPourcentage = new Slider(0.0,1.0,0.5);

        if(isGenRadom) {
            width.setAlignment(Pos.CENTER);
            width.setPadding(new Insets(10));
            Label widthText = new Label("Largeur : ");
            spinnerWidth.setEditable(true);
            configSpinner(spinnerWidth, 10, 10, Labyrinthe.MAX_WIDTH);
            width.getChildren().addAll(widthText, spinnerWidth);
            walls.setAlignment(Pos.CENTER);
            walls.setPadding(new Insets(10));
            Label wallsText = new Label("Murs (%) : ");
            Label indication = new Label("50 %");
            sliderPourcentage.valueProperty().addListener((observable, oldValue, newValue) -> {
                indication.setText(String.format("%.0f", sliderPourcentage.getValue() * 100) + " %");
            });
            walls.getChildren().addAll(wallsText,  sliderPourcentage, indication);
        }

        VBox generation = new VBox();
        generation.setAlignment(Pos.CENTER);
        generation.setPadding(new Insets(10));
        generation.setSpacing(10);
        Label genLabel = new Label("Mode de génération du Labyrinthe : ");
        HBox genButtons = new HBox();
        genButtons.setAlignment(Pos.CENTER);
        genButtons.setPadding(new Insets(10));
        genButtons.setSpacing(10);
        Button random = new Button("Aléatoire");
        Button perfect = new Button("Parfait");
        ModeProgressView.setSelectedButtonStyle(isGenRadom ? random : perfect);
        ModeProgressView.setUnselectedButtonStyle(isGenRadom ? perfect : random);
        updateGenButtons(random, perfect);
        genButtons.getChildren().addAll(random, perfect);
        generation.getChildren().addAll(genLabel, genButtons);

        Button buttonCreerLaby = new Button("Creer labyrinthe");
        setButtonStyle(buttonCreerLaby);
        buttonCreerLaby.setPadding(new Insets(20));
        form.getChildren().addAll(title, desc, generation, height, width,  walls, buttonCreerLaby);
        content.getChildren().add(form);

        buttonCreerLaby.setOnAction(e -> {
            if(this.isGenRadom){
                controleur.creerLabyrinth(spinnerWidth.getValue(), spinnerHeight.getValue(), sliderPourcentage.getValue(), new RandomGen());
            } else {
                controleur.creerLabyrinth(spinnerHeight.getValue(), spinnerHeight.getValue(), 0.5, new LabyParfait());
            }
            MenuView.INSTANCE.close();
            controleur.show();
            launchLevel();
        });

        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(100));
        this.setCenter(content);

    }

    private void updateGenButtons(Button rand, Button perf) {
        rand.setOnAction(e -> {
            this.isGenRadom = true;
            ModeProgressView.setSelectedButtonStyle(rand);
            ModeProgressView.setUnselectedButtonStyle(perf);
            showMenu();
        });
        perf.setOnAction(e -> {
            this.isGenRadom = false;
            ModeProgressView.setSelectedButtonStyle(perf);
            ModeProgressView.setUnselectedButtonStyle(rand);
            showMenu();
        });
    }

    public void configSpinner(Spinner<Integer> sp, int start, int min, int max) {
        SpinnerValueFactory.IntegerSpinnerValueFactory valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(min, max, start, isGenRadom ? 1 : 2);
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

    private void launchLevel() {
        AudioPlayer.stopAllSounds();
        AudioPlayer menu = new AudioPlayer("src/main/resources/sound/Free");
        menu.playLoop();
    }

    public void setControleur(ModeLibreControleur controleur){this.controleur=controleur;}
}
