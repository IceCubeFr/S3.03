package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class LabyView extends Stage implements  LabyrintheObserver {
    protected VBox conteneurPrincipal;
    protected LabyrintheControleur controleur;
    protected Rectangle[][] labyrinth;
    protected GridPane dessin = new GridPane();
    private final int TAILLE_PIXEL = 20;
    private int timer;
    private int posX;
    private int posY;

    public LabyView(){
        timer = 0;
        conteneurPrincipal = new VBox();
        Label title = new Label("Labyrinthe");
        title.setFont(new Font(32));
        title.setPadding(new Insets(10));
        HBox level = new HBox();
        Label desc = new Label("Niveau de test. Tentative : N/A.\nPour vous déplacer, cliquez sur la case que vous souhaitez ou sur :\nZ ou Flèche haut : Vers le haut\nQ ou Flèche gauche ; Vers la gauche\nS ou Flèche bas : Vers le bas\nD ou Flèche droite : Vers la droite");
        desc.setPadding(new Insets(30));
        Label time = new Label("Temps: 0s");
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    timer++;
                    time.setText("Temps: " + timer + "s");
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        dessin.setPadding(new Insets(100));
        level.getChildren().addAll(dessin);
        conteneurPrincipal.getChildren().addAll(title, desc, level, time);
        conteneurPrincipal.setPadding(new Insets(30, 0, 0, 50));

        dessin.setOnMouseClicked(e -> {
            controleur.deplacerUtilisateur((int)(e.getX()/TAILLE_PIXEL - 6), (int)(e.getY()/TAILLE_PIXEL - 6));
            System.out.println((int)(e.getX()/TAILLE_PIXEL - 6) + " " +  (int)(e.getY()/TAILLE_PIXEL - 6));
        });
        this.setScene(new Scene(conteneurPrincipal,0,0));
        this.setFullScreen(true);
        this.setTitle("Labyrinth");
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

    public void setControleur(LabyrintheControleur controleur){this.controleur=controleur;}

    public void paintWall(int x, int y) {
        if(x < 0 || y < 0 || x >= this.labyrinth.length || y >= this.labyrinth[0].length){return;}
        try{
            labyrinth[x][y]= new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,new ImagePattern(new Image(new FileInputStream("img/buisson.png"))));
        }catch(Exception e){
            labyrinth[x][y]= new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL, Color.BLACK);
        }
    }

    @Override
    public void updateLabyrinthe(Labyrinthe l){
        labyrinth = new Rectangle[l.getLength()][l.getWidth()];
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),0,i);
        }
        for(int i = 0; i < l.getWidth(); i++){
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),i+1,0);

            for(int j = 0; j < l.getLength(); j++){
                if(l.getCellule(i,j).isMur()){
                    paintWall(i,j);
                }else{
                    labyrinth[i][j]=new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.WHITE);
                }
                dessin.add(labyrinth[i][j],i+1,j+1);
            }
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),i+1,labyrinth[0].length+1);
        }
        for(int i = 0; i < labyrinth[0].length + 2; i++) {
            dessin.add(new Rectangle(TAILLE_PIXEL, TAILLE_PIXEL, Color.BLACK),labyrinth.length+1,i);
        }
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
        this.setWidth((l.getLength()) * this.TAILLE_PIXEL);
        this.setHeight(33+(l.getWidth()) * this.TAILLE_PIXEL);
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {
        labyrinth[posX][posY].setFill(Color.WHITE);
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
    }
}
