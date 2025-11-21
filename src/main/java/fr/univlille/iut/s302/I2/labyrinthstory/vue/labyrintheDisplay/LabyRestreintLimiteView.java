package fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.labyrinthe.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.musics.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import static javafx.scene.input.KeyCode.*;

public class LabyRestreintLimiteView extends Stage implements LabyrintheObserver {
    private BorderPane conteneurPrincipal = new BorderPane();
    private LabyrintheControleur controleur;
    private Rectangle[][] labyrinth;
    private GridPane dessin;
    private GridPane map;
    private final static int TAILLE_PIXEL= 20;
    private final static int TAILLE_PIXEL_MAP = 10;
    private final int DISTANCE_VISION;
    private int timer;
    private int posX;
    private int posY;
    private Timeline timeline;
    private Label timeText;
    private Label desc = new Label();
    public static final String WALL_PATH = "src/main/resources/img/buisson.png";

    public LabyRestreintLimiteView(int distanceVision){
        this.setScene(new Scene(conteneurPrincipal));
        setBinds();
        DISTANCE_VISION = distanceVision;
        timer = 0;
        HBox header = MenuView.getHeader(this, true);
        this.conteneurPrincipal.setTop(header);

        map = new GridPane();
        dessin = new GridPane();

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        Label title = new Label("Labyrinthe");
        title.setFont(new Font(32));
        title.setPadding(new Insets(10));
        HBox level = new HBox();
        desc.setPadding(new Insets(30));
        timeText = new Label("Temps: 0s");
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    timer++;
                    timeText.setText("Temps: " + timer + "s");
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        level.getChildren().addAll(map,dessin);
        dessin.setAlignment(Pos.TOP_CENTER);
        level.setAlignment(Pos.TOP_CENTER);
        content.getChildren().addAll(title, desc, timeText, level);
        content.setPadding(new Insets(30, 0, 0, 50));

        this.conteneurPrincipal.setCenter(content);

        this.setOnCloseRequest(e -> {
            AudioPlayer.stopAllSounds();
            MenuView.INSTANCE.showMenu();
        });
        this.setFullScreen(true);
        this.setTitle("Labyrinthe");
        this.show();
    }

    private void setBinds() {
        this.desc.setText("Objectif: Atteindre la case violette.\nPour vous déplacer, cliquez sur la case que vous souhaitez ou sur :\n" + Labyrinthe.top + " ou Flèche haut : Vers le haut\n" + Labyrinthe.left + " ou Flèche gauche ; Vers la gauche\n" + Labyrinthe.bottom + " ou Flèche bas : Vers le bas\n" + Labyrinthe.right + " ou Flèche droite : Vers la droite");
        this.getScene().setOnKeyPressed(e -> {
            KeyCode code = e.getCode();
            if(code == UP || code == Labyrinthe.top) {
                controleur.deplacerUtilisateur(controleur.getx(), controleur.gety() - 1);
            } else if(code == DOWN || code == Labyrinthe.bottom) {
                controleur.deplacerUtilisateur(controleur.getx(), controleur.gety() + 1);
            } else if(code == LEFT || code == Labyrinthe.left) {
                controleur.deplacerUtilisateur(controleur.getx() - 1, controleur.gety());
            } else if(code == RIGHT || code == Labyrinthe.right) {
                controleur.deplacerUtilisateur(controleur.getx()+1, controleur.gety());
            }
        });
    }

    @Override
    public void setControleur(LabyrintheControleur controleur) {
        this.controleur = controleur;
        paintLaby();
    }

    @Override
    public void updateBinds() {
        setBinds();
    }

    public void paintWall(int x, int y, int taillePixel) {
        if(x < 0 || y < 0 || x >= this.labyrinth.length || y >= this.labyrinth[0].length){return;}
        try{
            labyrinth[x][y]= new Rectangle(taillePixel,taillePixel,new ImagePattern(new Image(new FileInputStream("src/main/resources/img/buisson.png"))));
        }catch(Exception e){
            labyrinth[x][y]= new Rectangle(taillePixel,taillePixel, Color.BLACK);
        }
    }
    public Color getCellColor(int i, int j) {
        if(controleur.getx() == i && controleur.gety() == j) {
            return Color.BLUE;
        }
        if(controleur.getEntree().equals(controleur.getCellule(i, j))) {
            return Color.TURQUOISE;
        }
        if(controleur.getSortie().equals(controleur.getCellule(i, j))) {
            return Color.PURPLE;
        }
        return Color.WHITE;
    }


    public void paintLaby() {
        AudioPlayer transition = new AudioPlayer("src/main/resources/sound/Effects/bubble-transition.mp3");
        transition.play();
        labyrinth = new Rectangle[controleur.getHeight()][controleur.getWidth()];
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            map.add(new Rectangle(TAILLE_PIXEL_MAP, TAILLE_PIXEL_MAP, Color.BLACK),0,i);
        }
        for(int i = 0; i < controleur.getHeight(); i++){
            map.add(new Rectangle(TAILLE_PIXEL_MAP, TAILLE_PIXEL_MAP, Color.BLACK),i+1,0);

            for(int j = 0; j < controleur.getWidth(); j++){
                labyrinth[i][j] = new Rectangle(TAILLE_PIXEL_MAP, TAILLE_PIXEL_MAP, Color.GREY);
                map.add(labyrinth[i][j],i+1,j+1);
            }
            map.add(new Rectangle(TAILLE_PIXEL_MAP, TAILLE_PIXEL_MAP, Color.BLACK),i+1,labyrinth[0].length+1);
        }
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            map.add(new Rectangle(TAILLE_PIXEL_MAP, TAILLE_PIXEL_MAP, Color.BLACK),labyrinth.length+1,i);
        }
    }

    @Override
    public void updateLabyrinthe(Labyrinthe l) throws FileNotFoundException {
        paintLaby();
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {
        posX = l.getPosX();
        posY = l.getPosY();
        for(int i = 0; i < DISTANCE_VISION*2+1; i++){
            for(int k = 0; k < DISTANCE_VISION*2+1; k++){
                int x = posX - DISTANCE_VISION + i;
                int y = posY - DISTANCE_VISION + k;
                if(x < 0 || y < 0 || x > l.getHeight()-1 || y > l.getWidth()-1){
                    dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL, Color.BLACK),i,k);
                }else{
                    try{
                        if(l.getCellule(x,y).equals(l.getEntree())){
                            dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.TURQUOISE),i,k);
                        }else if(l.getCellule(x,y).equals(l.getSortie())){
                            dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.PURPLE),i,k);
                        }else if(l.getCellule(x,y).isMur()){
                            dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,new ImagePattern(new Image(new FileInputStream("src/main/resources/img/buisson.png")))),i,k);
                        }else{
                            dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.WHITE),i,k);
                        }
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
                if(x < 0 || y < 0 || x > l.getHeight()-1 || y > l.getWidth()-1){

                }else{
                    if(controleur.getCellule(x,y).isMur()){
                        try{
                            labyrinth[x][y].setFill(new ImagePattern(new Image(new FileInputStream(WALL_PATH))));
                        }catch(Exception e){
                            labyrinth[x][y].setFill(Color.BLACK);
                        }
                    }else{
                        labyrinth[x][y].setFill(Color.WHITE);
                    }

                }

            }
        }
        dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.BLUE),DISTANCE_VISION,DISTANCE_VISION);
        if(l.getSortie().equals(new Cellule(posX, posY, false))) {
            AudioPlayer.stopAllSounds();
            this.controleur.finExec(timer);
            this.close();
        }
    }
}
