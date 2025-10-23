package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.control.Label;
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
    private Rectangle[][] labyrinth;
    private GridPane dessin;
    private GridPane map;
    private final static int TAILLE_PIXEL= 20;
    private final static int TAILLE_PIXEL_MAP= 10;
    private int timer;
    private int posX;
    private int posY;

    public LabyRestreintView(){
        map = new GridPane();
        dessin = new GridPane();

        conteneurPrincipal.getChildren().addAll(map,dessin);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Labyrinthe");
        this.show();
    }

    @Override
    public void setControleur(LabyrintheControleur controleur) {
        this.controleur = controleur;
        paintMap();
    }

    public void paintWall(int x, int y, int taillePixel) {
        if(x < 0 || y < 0 || x >= this.labyrinth.length || y >= this.labyrinth[0].length){return;}
        try{
            labyrinth[x][y]= new Rectangle(taillePixel,taillePixel,new ImagePattern(new Image(new FileInputStream("img/buisson.png"))));
        }catch(Exception e){
            labyrinth[x][y]= new Rectangle(taillePixel,taillePixel, Color.BLACK);
        }
    }

    public void paintMap() {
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

    public void paintLaby() {

    }


    @Override
    public void updateLabyrinthe(Labyrinthe l) throws FileNotFoundException {
        paintMap();
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {

    }
}
