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
import javafx.scene.image.PixelReader;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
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
    protected static VBox mainBox;
    private final static int BUTTON_SIZE = 350;
    private final static int QUIT_BUTTON_WIDTH = 40;
    public final static Font TITLE_FONT = new Font(32);
    public final static Font DESCRIPTION_FONT = new Font(24);
    public final static Insets DEFAULT_PADDING = new Insets(10);
    public final static Insets BIGGER_PADDING = new Insets(20);
    private final static int MAX_GAMEMODES = 6;
    private final static String ACCENT_COLOR = "#033544";
    public final static MenuView INSTANCE = new MenuView();

    // Récupérer les Couleurs pour faire varier la couleur du texte
    public String textColorForBackground(Color c) {
        double brightness = (c.getRed() * 0.299 +
                c.getGreen() * 0.587 +
                c.getBlue() * 0.114);

        return (brightness > 0.5) ? "black" : "white";
    }
    public Color averageColor(Image img) {
        PixelReader pr = img.getPixelReader();
        double r = 0, g = 0, b = 0;
        int w = (int) img.getWidth();
        int h = (int) img.getHeight();
        int total = w * h;

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                Color c = pr.getColor(x, y);
                r += c.getRed();
                g += c.getGreen();
                b += c.getBlue();
            }
        }

        return new Color(r / total, g / total, b / total, 1.0);
    }
    // ---------------------------------------------------------------------------

    public void setControleur(MenuControleur controleur){this.controleur=controleur;}

    private void setButtonStyle(Button b, String path) {
        String textColor = "white";
        try {
            Image img = new Image(path);
            Color avg = averageColor(img);
            textColor = textColorForBackground(avg);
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
        b.setStyle(b.getStyle() + "-fx-text-fill: " + textColor + "; -fx-font-size: 20px;");
        b.setPadding(new Insets(BUTTON_SIZE, 10, 10, 10));
        b.setMinWidth(BUTTON_SIZE);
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
            if(!INSTANCE.isShowing()) {
                stg.close();
                INSTANCE.showMenu();
            } else {
                INSTANCE.conteneurPrincipal.setCenter(mainBox);
            }
        });
        homeBox.setAlignment(Pos.CENTER);
        homeBox.setPadding(DEFAULT_PADDING);
        homeBox.getChildren().add(home);
        HBox settingsBox = new HBox();
        ImageView settings = new ImageView(new Image(SETTING_PATH, 20, 20, true, true));
        settingsBox.setOnMouseClicked(e -> {
            SettingsView settingsView = new SettingsView();
        });
        settingsBox.setAlignment(Pos.CENTER);
        settingsBox.setPadding(DEFAULT_PADDING);
        settingsBox.getChildren().add(settings);
        Region leftSpace = new Region();
        HBox.setHgrow(leftSpace, Priority.ALWAYS);
        Region rightSpace = new Region();
        HBox.setHgrow(rightSpace, Priority.ALWAYS);
        Label title = new Label("Une histoire de Labyrinthes");
        title.setPadding(DEFAULT_PADDING);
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
        VBox left = new VBox();
        Button quit = new  Button("Quitter");
        quit.setOnAction(e -> {this.close();});
        quit.setPadding(DEFAULT_PADDING);
        quit.setMinWidth(QUIT_BUTTON_WIDTH);
        ModeLibreView.setButtonStyle(quit);
        left.getChildren().add(quit);
        left.setPadding(BIGGER_PADDING);
        conteneurPrincipal.setLeft(left);
        VBox right = new VBox();
        Region rg = new Region();
        rg.setMinWidth(QUIT_BUTTON_WIDTH);
        rg.setPadding(DEFAULT_PADDING);
        right.getChildren().add(rg);
        right.setPadding(BIGGER_PADDING);
        conteneurPrincipal.setRight(right);
        mainBox = new VBox();
        Label title = new Label("Une histoire de Labyrinthes");
        title.setPadding(DEFAULT_PADDING);
        title.setFont(TITLE_FONT);
        Label desc = new Label("Choisissez votre mode de jeu :");
        desc.setFont(DESCRIPTION_FONT);
        desc.setPadding(DEFAULT_PADDING);
        mainBox.getChildren().addAll(title, desc);
        VBox.setVgrow(mainBox, Priority.ALWAYS);
        HBox line = new HBox();
        line.setAlignment(Pos.CENTER);
        line.setStyle("-fx-border-width: 20px; -fx-border-style: solid; -fx-border-color: " + ACCENT_COLOR + ";");
        line.setMinWidth(BUTTON_SIZE);
        line.setMaxWidth(BUTTON_SIZE*3+40); // *3 = 3 boutons, + 40 = border size
        HBox.setHgrow(line, Priority.ALWAYS);
        int items = 0;
        List<GameMode> gamemodes = this.controleur.getAllGameModes();
        while(items < Math.min(gamemodes.size(), MAX_GAMEMODES)) {
            GameMode gm = gamemodes.get(items);
            Button button = new Button(gm.getName());
            setButtonStyle(button,gm.getPicturePath());
            button.setOnAction(e -> {
                controleur.select(gm);
            });
            line.getChildren().add(button);
            items++;
            if(items % 3 == 0) {
                mainBox.getChildren().add(line);
                line = new HBox();
                line.setAlignment(Pos.CENTER);
                line.setStyle("-fx-border-width: 20px; -fx-border-style: solid; -fx-border-color: " + ACCENT_COLOR + ";");
                line.setMinWidth(BUTTON_SIZE);
                line.setMaxWidth(BUTTON_SIZE*3+40);
                HBox.setHgrow(line, Priority.ALWAYS);
            }
        }
        conteneurPrincipal.setTop(header);
        mainBox.setAlignment(Pos.CENTER);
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
        this.setFullScreen(true);
        this.setTitle("Menu");
        this.show();
    }
}
