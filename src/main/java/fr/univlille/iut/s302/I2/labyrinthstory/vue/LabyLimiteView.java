package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.AudioPlayer;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LabyLimiteView extends Stage implements LabyrintheObserver {
    private BorderPane conteneurPrincipal = new BorderPane();
    private LabyrintheControleur controleur;
    private Rectangle[][] labyrinth;
    private GridPane dessin;
    private final static int TAILLE_PIXEL= 20;
    private final static int DISTANCE_VISION = 2;
    private int timer;
    private int posX;
    private int posY;
    private Timeline timeline;

    public static final String WALL_PATH = "src/main/resources/img/buisson.png";

    public LabyLimiteView(){
        AudioPlayer transition = new AudioPlayer("src/main/resources/sound/Effects/bubble-transition.mp3");
        transition.play();
        timer = 0;
        Label timeText = new Label("Temps: 0s");
        timeText.setPadding(new Insets(30));
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            timer++;
            timeText.setText("Temps: " + timer + "s");
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        HBox header = MenuView.getHeader(this);
        this.conteneurPrincipal.setTop(header);

        HBox content = new HBox();
        dessin = new GridPane();

        content.getChildren().addAll(dessin, timeText);

        this.conteneurPrincipal.setCenter(content);

        this.setScene(new Scene(conteneurPrincipal,600,400));
        this.setResizable(false);
        this.setTitle("Labyrinthe");
        this.show();
        this.getScene().setOnKeyPressed(e -> {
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

    @Override
    public void setControleur(LabyrintheControleur controleur) {
        this.controleur = controleur;
        paintLaby();
    }

    @Override
    public void paintLaby() {
        posX = controleur.getx();
        posY = controleur.gety();
        labyrinth = new Rectangle[controleur.getHeight()][controleur.getWidth()];
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),0,i);
        }
        for(int i = 0; i < controleur.getHeight(); i++){
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),i+1,0);
            for(int j = 0; j < controleur.getWidth(); j++){
                labyrinth[i][j] = new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.WHITE);
                dessin.add(labyrinth[i][j],i+1,j+1);
            }
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),i+1,labyrinth[0].length+1);
        }
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),labyrinth.length+1,i);
        }
        labyrinth[posX][posY].setFill(Color.BLUE);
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

                }else{
                    if(controleur.getCellule(x,y).isMur()){
                        try{
                            labyrinth[x][y].setFill(new ImagePattern(new Image(new FileInputStream(WALL_PATH))));
                        }catch(Exception e){
                            labyrinth[x][y].setFill(Color.BLACK);
                        }
                    }else{
                        labyrinth[x][y].setFill(getCellColor(x,y));
                    }

                }

            }
        }
        if(this.controleur.getSortie().equals(new Cellule(posX, posY, false))) {
            endLevel();
        }
    }

    @Override
    public void close() {
        super.close();
        AudioPlayer.stopAllSounds();
        System.out.println("j'ai tout stoppé hihi");
    }

}
