package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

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

        this.setScene(new Scene(conteneurPrincipal,200,200));
        this.setTitle("Labyrinth");
        this.show();
    }

    public void setControleur(LabyrintheControleur controleur){this.controleur=controleur;}

    @Override
    public void updateLabyrinthe(Labyrinthe l) {
        labyrinth = new Rectangle[l.getLength()][l.getWidth()];
        for(int i=0;i<labyrinth.length;i++){
            for(int j=0;j<labyrinth[i].length;j++){
                if(l.getCellule(i,j).isMur()){
                    labyrinth[i][j]=new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.BLACK);
                }else{
                    labyrinth[i][j]=new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.RED);
                }
                dessin.add(labyrinth[i][j],i,j);
            }
        }
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {
        if(l.getCellule(posX,posY).isMur()){
            labyrinth[posX][posY].setFill(Color.BLACK);
        }else{
            labyrinth[posX][posY].setFill(Color.RED);
        }
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
    }
}
