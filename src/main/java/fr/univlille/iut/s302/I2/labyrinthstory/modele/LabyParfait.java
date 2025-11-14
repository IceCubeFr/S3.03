package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.util.ArrayList;
import java.util.Random;

public class LabyParfait implements LabyGen{

    public void init(Labyrinthe laby){
        Cellule[][] cells = new Cellule[laby.getHeight()][laby.getWidth()];
        for(int i=0; i < laby.getHeight(); i++){
            for(int j = 0; j< laby.getWidth(); j++){
                cells[i][j] = new Cellule(i, j, true);
            }
        }
        laby.setLabyrinthe(cells);
        cells[2][0].setMur(false);
        laby.setEntree(cells[2][0]);
        cells[laby.getHeight()-1][laby.getWidth()-1].setMur(false);
        laby.setSortie( cells[laby.getHeight()-1][laby.getWidth()-1]);
    }

    @Override
    public Labyrinthe generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs) {
        Labyrinthe laby = new Labyrinthe(height, width, canSeeAll, gm, etape, challenge, new ArrayList<>());
        laby.setPourcentage((int)(pourcentage*100));
        int limite = (int)((pourcentage * (width*height)));
        this.init(laby);
        this.parcours(laby, width*height - limite);
        return laby;
    }

    public void parcours(Labyrinthe laby, int limite) {
        Cellule cell = laby.getEntree();
        ArrayList<Cellule> voisins;
        UnePile<Cellule> chemin = new UnePile<>(laby.getHeight() * laby.getWidth());
        ArrayList<Cellule> parcouru = new ArrayList<>();
        chemin.push(cell);
        parcouru.add(cell);
        Random rand = new Random();
        while (!chemin.isEmpty() && (cell.getX() != laby.getSortie().getX() && cell.getY() != laby.getSortie().getY())) {
            cell = chemin.peek();
            voisins = listeVoisins(cell, laby, parcouru);
            if(voisins.isEmpty()){
                cell = chemin.remove();
            }else{
                cell.setMur(false);
                cell = voisins.get(rand.nextInt(voisins.size()));
                cell.setMur(false);
                chemin.push(cell);
                parcouru.add(cell);
            }
        }
    }

    public boolean estBordure(Labyrinthe laby, Cellule cell){
        if(!cell.equals(laby.getSortie())) {
            if (cell.getX() == 0 || cell.getY() == 0 || cell.getX() == laby.getHeight() - 1 || cell.getY() == laby.getWidth() -1) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Cellule> listeVoisins(Cellule cellule, Labyrinthe laby, ArrayList<Cellule> parcouru){
        ArrayList<Cellule> voisins = new ArrayList<>();
        int[][] directions = {{0,1},{1,0},{-1,0},{0,-1}};
        for(int i =0; i< directions.length; i++){
            if(laby.getCellule((cellule.getX() + directions[i][0]), (cellule.getY()) + directions[i][1]) != null && !parcouru.contains(laby.getCellule((cellule.getX() + directions[i][0]), (cellule.getY()) + directions[i][1]))){
                voisins.add(laby.getCellule((cellule.getX() + directions[i][0]), (cellule.getY()) + directions[i][1]));
            }
        }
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