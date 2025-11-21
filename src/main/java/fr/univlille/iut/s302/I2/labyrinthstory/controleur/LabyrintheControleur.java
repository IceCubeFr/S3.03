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

    public int getHeight() {return modele.getHeight();}
    public int getWidth() {return modele.getWidth();}

    public void deplacerUtilisateur(int x, int y){
        modele.move(x,y);
    }
    public int getx() {return this.modele.getPosX();}
    public int gety() {return this.modele.getPosY();}

    public Cellule getCellule(int i, int j) {return modele.getCellule(i, j);}

    public void paintLaby() {
        vue.paintLaby();
    }

    public void setModele(Labyrinthe modele) {
        this.modele = modele;
    }

    public void finExec(int score){
        this.modele.finExec(score);
    }

    public void setPos(Cellule entree) {
        modele.setPosX(entree.getX());
        modele.setPosY(entree.getY());
    }

    public void tick(int time) {modele.tick(time);}
}
