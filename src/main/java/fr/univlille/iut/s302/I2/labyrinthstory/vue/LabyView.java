package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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

    public LabyView(){
        conteneurPrincipal = new HBox();
        conteneurPrincipal.getChildren().add(dessin);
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
                    labyrinth[i][j]=new Rectangle(10,10,Color.BLACK);
                }else{
                    labyrinth[i][j]=new Rectangle(10,10,Color.RED);
                }
                dessin.add(labyrinth[i][j],i,j);
            }
        }
    }

    @Override
    public void updateDeplacement(int x, int y) {

    }
}
