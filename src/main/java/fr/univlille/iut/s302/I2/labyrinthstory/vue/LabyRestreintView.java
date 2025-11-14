package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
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
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LabyRestreintView extends Stage implements  LabyrintheObserver {
    private BorderPane conteneurPrincipal = new BorderPane();
    private LabyrintheControleur controleur;
    private Rectangle[][] labyrinth;
    private GridPane dessin;
    private GridPane map;
    private final static int TAILLE_PIXEL= 20;
    private final static int TAILLE_PIXEL_MAP = 10;
    private final static int DISTANCE_VISION = 3;
    private int timer;
    private int posX;
    private int posY;
    private Timeline timeline;

    public LabyRestreintView(){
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
        content.setAlignment(Pos.TOP_CENTER);
        map = new GridPane();
        dessin = new GridPane();

        content.getChildren().addAll(map,dessin, timeText);

        this.conteneurPrincipal.setCenter(content);

        this.setScene(new Scene(conteneurPrincipal));
        this.setResizable(false);
        this.setFullScreen(true);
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

    @Override
    public void setControleur(LabyrintheControleur controleur) {
        this.controleur = controleur;
        paintLaby();
    }

    public void paintWall(int x, int y, int taillePixel) {
        if(x < 0 || y < 0 || x >= this.labyrinth.length || y >= this.labyrinth[0].length){return;}
        try{
            labyrinth[x][y]= new Rectangle(taillePixel,taillePixel,new ImagePattern(new Image(new FileInputStream("src/main/resources/img/buisson.png"))));
        }catch(Exception e){
            labyrinth[x][y]= new Rectangle(taillePixel,taillePixel, Color.BLACK);
        }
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
                if(controleur.getCellule(i,j).isMur()){
                    paintWall(i,j,TAILLE_PIXEL_MAP);
                } else {
                    labyrinth[i][j] = new Rectangle(TAILLE_PIXEL_MAP, TAILLE_PIXEL_MAP,Color.WHITE);
                }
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

            }
        }
        dessin.add(new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.BLUE),DISTANCE_VISION,DISTANCE_VISION);
        if(l.getSortie().equals(new Cellule(posX, posY, false))) {
            this.controleur.finExec(timer);
            this.close();
        }
    }

    @Override
    public void close() {
        super.close();
        AudioPlayer.stopAllSounds();
        System.out.println("j'ai tout stoppé hihi");
    }
}
