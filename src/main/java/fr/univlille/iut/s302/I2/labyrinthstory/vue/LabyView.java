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
            controleur.deplacerUtilisateur((int)(e.getX()/TAILLE_PIXEL-1), (int)(e.getY()/TAILLE_PIXEL-1));
            System.out.println((int)(e.getX()/TAILLE_PIXEL-1) + " " +  (int)(e.getY()/TAILLE_PIXEL-1));
        });
        this.setScene(new Scene(conteneurPrincipal,240,240));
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

    @Override
    public void updateLabyrinthe(Labyrinthe l) {
        labyrinth = new Rectangle[l.getLength()][l.getWidth()];
        for(int i=0;i<l.getLength()+2;i++){
            dessin.add(new Rectangle(20,20,Color.GREEN),0,i);
            dessin.add(new Rectangle(20,20,Color.GREEN),l.getWidth()+2,i);
        }
        for(int i=1;i<l.getWidth()+1;i++){
            dessin.add(new Rectangle(20,20,Color.GREEN),i,0);
            dessin.add(new Rectangle(20,20,Color.GREEN),i,l.getWidth()+1);
        }


        for(int i=0;i<labyrinth.length;i++){
            for(int j=0;j<labyrinth[i].length;j++){
                if(l.getCellule(i,j).isMur()){
                    labyrinth[i][j]=new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.BLACK);
                }else{
                    labyrinth[i][j]=new Rectangle(TAILLE_PIXEL,TAILLE_PIXEL,Color.WHITE);
                }
                dessin.add(labyrinth[i][j],i+1,j+1);
            }
        }
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
        this.setWidth((l.getWidth()+2) * this.TAILLE_PIXEL);
        this.setHeight((l.getLength()+2) * this.TAILLE_PIXEL);
    }

    @Override
    public void updateDeplacement(Labyrinthe l) {
        if(l.getCellule(posX,posY).isMur()){
            labyrinth[posX][posY].setFill(Color.BLACK);
        }else{
            labyrinth[posX][posY].setFill(Color.WHITE);
        }
        posX = l.getPosX();
        posY = l.getPosY();
        labyrinth[posX][posY].setFill(Color.BLUE);
    }
}
