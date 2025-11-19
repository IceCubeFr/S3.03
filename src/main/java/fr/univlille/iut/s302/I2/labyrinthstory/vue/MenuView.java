package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import com.sun.javafx.sg.prism.MediaFrameTracker;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.MenuControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.GameMode;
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
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MenuView extends Stage {
    private MenuControleur controleur;
    public static final String HOME_PATH = "file:src/main/resources/img/home.png";
    public static final String SETTING_PATH = "file:src/main/resources/img/settings.png";
    protected BorderPane conteneurPrincipal;
    private final static int BUTTON_SIZE = 400;
    private final static int MAX_GAMEMODES = 6;
    public final static MenuView INSTANCE = new MenuView();

    public void setControleur(MenuControleur controleur){this.controleur=controleur;}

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
        } catch(Exception e) {
            b.setBackground(new Background(new BackgroundFill(Color.ALICEBLUE,  CornerRadii.EMPTY, Insets.EMPTY)));
        }
        ColorAdjust hoverEffect = new ColorAdjust();
        hoverEffect.setBrightness(-0.3);
        b.setEffect(hoverEffect);
        b.setOnMouseEntered(e -> {b.setEffect(null);});
        b.setOnMouseExited(e -> {b.setEffect(hoverEffect);});
        b.setStyle(b.getStyle() + "-fx-text-fill: white; -fx-font-size: 20px;");
        b.setPadding(new Insets(BUTTON_SIZE, 10, 10, 10));
        b.setMinWidth(BUTTON_SIZE);
        HBox.setHgrow(b, Priority.ALWAYS);
        VBox.setVgrow(b, Priority.ALWAYS);
    }

    public static HBox getHeader(Stage stg) {
        return getHeader(stg, false);
    }

    public static HBox getHeader(Stage stg, boolean stopMusic) {
        HBox header = new HBox();
        HBox.setHgrow(header, Priority.ALWAYS);
        header.setStyle("-fx-background-color: lightgray;");
        HBox homeBox = new HBox();
        ImageView home = new ImageView(new Image(HOME_PATH, 20, 20, true, true));
        homeBox.setOnMouseClicked(e -> {
            if(stopMusic){
                AudioPlayer.stopAllSounds();
            }
            stg.close();
            INSTANCE.showMenu();
        });
        homeBox.setAlignment(Pos.CENTER);
        homeBox.setPadding(new Insets(10));
        homeBox.getChildren().add(home);
        HBox settingsBox = new HBox();
        ImageView settings = new ImageView(new Image(SETTING_PATH, 20, 20, true, true));
        settingsBox.setOnMouseClicked(e -> {
            SettingsView settingsView = new SettingsView();
        });
        settingsBox.setAlignment(Pos.CENTER);
        settingsBox.setPadding(new Insets(10));
        settingsBox.getChildren().add(settings);
        Region leftSpace = new Region();
        HBox.setHgrow(leftSpace, Priority.ALWAYS);
        Region rightSpace = new Region();
        HBox.setHgrow(rightSpace, Priority.ALWAYS);
        Label title = new Label("Une histoire de Labyrinthes");
        title.setPadding(new Insets(10));
        header.getChildren().addAll(homeBox, leftSpace, title,  rightSpace, settingsBox);
        return header;
    }

    public void showMenu() {
        conteneurPrincipal = new BorderPane();
        HBox header = getHeader(this);
        if(!AudioPlayer.isAudioPlaying()) {
            AudioPlayer menu = new AudioPlayer("src/main/resources/sound/Menu");
            menu.playLoop();
        }
        VBox mainBox = new VBox();
        VBox.setVgrow(mainBox, Priority.ALWAYS);
        HBox line = new HBox();
        HBox.setHgrow(line, Priority.ALWAYS);
        int items = 0;
        List<GameMode> gamemodes = this.controleur.getAllGameModes();
        while(items < Math.min(gamemodes.size(), MAX_GAMEMODES)) {
            GameMode gm = gamemodes.get(items);
            Button button = new Button(gm.getName());
            setButtonStyle(button,gm.getPicturePath());
            button.setOnAction(e -> {
                if(controleur.select(gm)) {this.close();}
            });
            line.getChildren().add(button);
            items++;
            if(items % 3 == 0) {
                mainBox.getChildren().add(line);
                line = new HBox();
                HBox.setHgrow(line, Priority.ALWAYS);
            }
        }
        conteneurPrincipal.setTop(header);
        conteneurPrincipal.setCenter(mainBox);
        Scene sc = new Scene(conteneurPrincipal);
        if(!line.getChildren().isEmpty()) {
            int lastItems = line.getChildren().size();
            for(int i = 0; i < lastItems; i++) {
                Button b = (Button)(line.getChildren().get(i));
                b.setMinWidth(3 * BUTTON_SIZE / lastItems);
            }
            mainBox.getChildren().add(line);
        }
        this.setScene(sc);
        this.setResizable(false);
        this.setTitle("Menu");
        this.show();
    }
}
