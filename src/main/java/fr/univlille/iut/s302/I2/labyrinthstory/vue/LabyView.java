package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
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
import java.util.Random;

public class LabyView extends Stage implements  LabyrintheObserver {
    protected BorderPane conteneurPrincipal;
    protected LabyrintheControleur controleur;
    protected Rectangle[][] labyrinth;
    protected GridPane dessin = new GridPane();
    private final static int TAILLE_PIXEL = 20;
    private int timer;
    private Timeline timeline;
    private Label timeText;
    private int posX;
    private int posY;
    public static final String WALL_PATH = "src/main/resources/img/buisson.png";

    public LabyView() {
        timer = 0;
        conteneurPrincipal = new BorderPane();
        AudioPlayer transition = new AudioPlayer("src/main/resources/sound/Effects/bubble-transition.mp3");
        transition.play();

        HBox header = MenuView.getHeader(this);
        conteneurPrincipal.setTop(header);

        VBox content = new VBox();
        content.setAlignment(Pos.TOP_CENTER);
        Label title = new Label("Labyrinthe");
        title.setFont(new Font(32));
        title.setPadding(new Insets(10));
        HBox level = new HBox();
        Label desc = new Label("Objectif: Atteindre la case violette.\nPour vous déplacer, cliquez sur la case que vous souhaitez ou sur :\nZ ou Flèche haut : Vers le haut\nQ ou Flèche gauche ; Vers la gauche\nS ou Flèche bas : Vers le bas\nD ou Flèche droite : Vers la droite");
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
        level.getChildren().addAll(dessin);
        dessin.setAlignment(Pos.TOP_CENTER);
        level.setAlignment(Pos.TOP_CENTER);
        content.getChildren().addAll(title, desc, timeText, level);
        content.setPadding(new Insets(30, 0, 0, 50));
        conteneurPrincipal.setCenter(content);

        dessin.setOnMouseClicked(e -> {
            controleur.deplacerUtilisateur((int)(e.getX()/TAILLE_PIXEL - 1), (int)(e.getY()/TAILLE_PIXEL - 1));
        });
        this.setScene(new Scene(conteneurPrincipal,0,0));
        this.setFullScreen(false);
        this.setTitle("Labyrinth");
        this.show();
        this.getScene().setOnKeyPressed(e -> {
            Random r = new Random();
            if(r.nextInt(10000) == 0) {
                playScreamer();
            }
            switch(e.getCode()) {
                case Z, UP:
                    controleur.deplacerUtilisateur(controleur.getx(), controleur.gety() - 1);
                    break;
                case D, RIGHT:
                    controleur.deplacerUtilisateur(controleur.getx()+1, controleur.gety());
                    break;
                case S, DOWN:
                    controleur.deplacerUtilisateur(controleur.getx(), controleur.gety() + 1);
                    break;
                case Q, LEFT:
                    controleur.deplacerUtilisateur(controleur.getx() - 1, controleur.gety());
                    break;
                default:
                    break;
            }
        });
        this.setFullScreen(true);
    }

    public void playScreamer() {
        AudioPlayer transition = new AudioPlayer("src/main/resources/sound/Effects/fahhhhhhhhhhhhhh.mp3");
        transition.play();
    }

    public void setControleur(LabyrintheControleur controleur){
        this.controleur=controleur;
        paintLaby();
    }

    public void paintWall(int x, int y) {
        if(x < 0 || y < 0 || x >= this.labyrinth.length || y >= this.labyrinth[0].length){return;}
        try{
            labyrinth[x][y]= new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,new ImagePattern(new Image(new FileInputStream(WALL_PATH))));
        }catch(Exception e){
            labyrinth[x][y]= new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL, Color.BLACK);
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

    public void endLevel() {
        controleur.finExec(timer);
    }

    public void paintLaby() {
        System.out.println(this.controleur.getHeight() + " hauteur et " + this.controleur.getWidth() + " largeur");
        labyrinth = new Rectangle[controleur.getHeight()][controleur.getWidth()];
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),0,i);
        }
        for(int i = 0; i < controleur.getHeight(); i++){
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),i+1,0);

            for(int j = 0; j < controleur.getWidth(); j++){
                if(controleur.getCellule(i,j).isMur()){
                    paintWall(i,j);
                } else {
                    labyrinth[i][j] = new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, getCellColor(i, j));
                }
                dessin.add(labyrinth[i][j],i+1,j+1);
            }
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),i+1,labyrinth[0].length+1);
        }
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),labyrinth.length+1,i);
        }
        posX = controleur.getx();
        posY = controleur.gety();
        labyrinth[posX][posY].setFill(Color.BLUE);
    }

    @Override
    public void updateLabyrinthe(Labyrinthe l){
        paintLaby();
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {
        int xVariation = l.getPosX() - posX;
        int yVariation = l.getPosY() - posY;
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(getCellColor(posX, posY));
        labyrinth[posX-xVariation][posY-yVariation].setFill(getCellColor(posX-xVariation, posY-yVariation));
        if(this.controleur.getSortie().equals(new Cellule(posX, posY, false))) {
            endLevel();
        }
    }

    @Override
    public void close() {
        super.close();
        AudioPlayer.stopAllSounds();
    }
}
