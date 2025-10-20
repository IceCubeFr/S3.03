package fr.univlille.iut.s302.I2.labyrinthstory.controleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

public class LabyrintheControleur {
    private Labyrinthe modele;
    private LabyView vue;

    public LabyrintheControleur(Labyrinthe modele, LabyView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public void deplacerUtilisateur(int x, int y){
        if(this.isMoveLegal(x, y)){
            modele.moov(x,y);
        }
        System.out.println("Position joueur : (" + this.getx() + ";" + this.gety() + ")");
    }
    public int getx() {return this.modele.getPosX();}
    public int gety() {return this.modele.getPosY();}
    public boolean isMoveLegal(int x, int y){return Math.abs(x - this.getx()) <= 1 && Math.abs(y - this.gety()) <= 1 && (x == this.getx() || y == this.gety());}
}
