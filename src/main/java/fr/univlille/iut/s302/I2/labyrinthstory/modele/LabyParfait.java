package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.util.ArrayList;
import java.util.Random;

public class LabyParfait implements LabyGen{

    public void init(Labyrinthe laby){
        Cellule[][] cells = new Cellule[laby.getHeight()][laby.getHeight()];
        for(int i=0; i < laby.getHeight(); i++){
            for(int j = 0; j< laby.getWidth(); j++){
                cells[i][j] = new Cellule(i, j, true);
            }
        }
        cells[2][0].setMur(false);
        laby.setEntree(cells[2][0]);
        laby.setLabyrinthe(cells);
    }

    @Override
    public Labyrinthe generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs) {
        Labyrinthe laby = new Labyrinthe(height, width, canSeeAll, gm, etape, challenge, new ArrayList<LabyrintheObserver>());
        laby.setPourcentage((int)(pourcentage*100));
        int limite = (int)((pourcentage * (width*height)));
        this.init(laby);
        this.parcours(laby, limite);
        return laby;
    }

    public void parcours(Labyrinthe laby, int limte){
        Cellule cell = laby.getEntree();
        Cellule[] voisins;
        UnePile<Cellule> chemin = new UnePile<>(limte);
        ArrayList<Cellule> parcouru = new ArrayList<>();
        chemin.push(cell);
        parcouru.add(cell);
        int[][] directions = {{0,1},{1,0},{-1,0},{0,-1}};
        Random rand = new Random();
        int randomInt;
        cell = laby.getCellule((cell.getX()),(cell.getY() + 1));
        chemin.push(cell);
        while(!(cell.equals(laby.getSortie())) && chemin.getSommet()<(laby.getWidth() * laby.getHeight() - limte)){
            voisins = voisins(cell, laby);
            randomInt = rand.nextInt(4);
            if (tropVoisins(voisins, parcouru)){
                chemin.remove();
                cell = chemin.peek();
            }
            else {
                cell = voisins[randomInt];
                chemin.push(cell);
            }
            if(estBordure(laby,cell) || parcouru.contains(cell) ){
                chemin.remove();
                cell = chemin.peek();
            }else{
                parcouru.add(cell);
                cell.setMur(false);
            }
        }
    }

    public boolean estBordure(Labyrinthe laby, Cellule cell){
        if(!cell.equals(laby.getSortie())) {
            if (cell.getX() == 0 || cell.getY() == 0 || cell.getX() == laby.getHeight() - 1 || cell.getY() == -1) {
                return true;
            }
        }
        return false;
    }

    public Cellule[] voisins(Cellule cellule, Labyrinthe laby){
        Cellule[] voisins = {laby.getCellule(cellule.getX()+1,cellule.getY()), laby.getCellule(cellule.getX()-1,cellule.getY()),
                laby.getCellule(cellule.getX(),cellule.getY()+1), laby.getCellule(cellule.getX(),cellule.getY()-1)};
        return voisins;
    }

    public boolean tropVoisins(Cellule[] voisins, ArrayList<Cellule> parcouru){
        int compt = 0;
        for(Cellule vois : voisins){
            if (parcouru.contains(vois)){
                compt ++;
            }
        }
        return compt>=2;
    }
}
