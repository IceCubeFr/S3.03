package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.awt.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class LabyView extends Stage implements  LabyrintheObserver {
    protected HBox conteneurPrincipal;
    protected LabyrintheControleur controleur;
    protected Rectangle[][] labyrinth;
    protected GridPane dessin = new GridPane();
    private final int TAILLE_PIXEL = 20;
    private int posX;
    private int posY;

    public LabyView(){
        conteneurPrincipal = new HBox();
        conteneurPrincipal.getChildren().add(dessin);

        dessin.setOnMouseClicked(e -> {
            controleur.deplacerUtilisateur((int)(e.getX()/TAILLE_PIXEL), (int)(e.getY()/TAILLE_PIXEL));
            System.out.println((int)(e.getX()/TAILLE_PIXEL) + " " +  (int)(e.getY()/TAILLE_PIXEL));
        });
        this.setScene(new Scene(conteneurPrincipal,0,0));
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
