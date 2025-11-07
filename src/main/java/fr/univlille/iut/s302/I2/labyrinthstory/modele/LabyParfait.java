package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.util.ArrayList;

public class LabyParfait {

    public void init(Labyrinthe laby){
        Cellule[][] cells = new Cellule[laby.getHeight()][laby.getHeight()];
        for(int i=0; i < laby.getHeight(); i++){
            for(int j = 0; j< laby.getWidth(); j++){
                cells[i][j] = new Cellule(i, j, true);
            }
        }
        //laby.setEntree(cells[2][0].setMur(false));
        laby.setLabyrinthe(cells);
    }
    public Labyrinthe generate(int pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge) {
        Labyrinthe laby = new Labyrinthe(height, width, canSeeAll, gm, etape, challenge, new ArrayList<LabyrintheObserver>());
        return laby;
    }
}
