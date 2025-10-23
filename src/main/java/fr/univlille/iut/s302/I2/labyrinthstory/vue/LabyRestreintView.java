package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LabyRestreintView extends Stage implements  LabyrintheObserver {
    private HBox conteneurPrincipal = new HBox();
    private LabyrintheControleur controleur;
    protected Rectangle[][] labyrinth;
    protected GridPane dessin;
    private final static int TAILLE_PIXEL = 20;
    private int timer;
    private int posX;
    private int posY;

    public LabyRestreintView(){
        dessin = new GridPane();

        conteneurPrincipal.getChildren().addAll(dessin);
        this.setScene(new Scene(conteneurPrincipal,300,50));
        this.setTitle("Labyrinthe");
        this.show();
    }

    @Override
    public void setControleur(LabyrintheControleur controleur) {
        this.controleur = controleur;
    }

    public void paintWall(int x, int y) {
        if(x < 0 || y < 0 || x >= this.labyrinth.length || y >= this.labyrinth[0].length){return;}
        try{
            labyrinth[x][y]= new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,new ImagePattern(new Image(new FileInputStream("img/buisson.png"))));
        }catch(Exception e){
            labyrinth[x][y]= new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL, Color.BLACK);
        }
    }

    public Color getCellColor(int i, int j) {
        if(controleur.getx() == i && controleur.gety() == j) {
            return Color.BLUE;
        }
        if(controleur.getCellule(i, j).equals(controleur.getEntree())) {
            return Color.TURQUOISE;
        }
        if(controleur.getCellule(i, j).equals(controleur.getSortie())) {
            return Color.PURPLE;
        }
        return Color.WHITE;
    }

    public void paintLaby() {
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
    public void updateLabyrinthe(Labyrinthe l) throws FileNotFoundException {
        paintLaby();
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {

    }
}
