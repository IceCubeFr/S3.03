package fr.univlille.iut.s302.I2.labyrinthstory.controleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Utilisateur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;
import jdk.jshell.execution.Util;

public class LabyrintheControleur {
    private Labyrinthe modele;
    private LabyrintheObserver vue;

    public LabyrintheControleur(Labyrinthe modele, LabyrintheObserver vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public Cellule getEntree() {return modele.getEntree();}

    public Cellule getSortie() {return modele.getSortie();}

    public Cellule[][] getCells() {return modele.getCells();}

    public int getPourcentage() {return modele.getPourcentage();}

    public void genererLabyrinthe(int pourcentage) {
        this.modele.genererLabyrinthe(pourcentage);
    }

    public int getHeight() {return modele.getHeight();}
    public int getWidth() {return modele.getWidth();}

    public void deplacerUtilisateur(int x, int y){
        if(this.isMoveLegal(x, y)){
            modele.move(x,y);
        }
    }
    public int getx() {return this.modele.getPosX();}
    public int gety() {return this.modele.getPosY();}
    public boolean isMoveLegal(int x, int y){return Math.abs(x - this.getx()) <= 1 && Math.abs(y - this.gety()) <= 1 && (x == this.getx() || y == this.gety());}

    public Cellule getCellule(int i, int j) {return modele.getCellule(i, j);}

    public void paintLaby() {
        vue.paintLaby();
    }

    public void finExec(int score){
        this.modele.finExec(score);
    }
}
