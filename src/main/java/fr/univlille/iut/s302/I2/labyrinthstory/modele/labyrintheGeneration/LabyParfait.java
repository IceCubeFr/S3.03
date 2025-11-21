package fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.GameMode;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay.LabyrintheObserver;

import java.util.ArrayList;
import java.util.Random;

public class LabyParfait implements LabyGen {

    public void init(Labyrinthe laby){
        Cellule[][] cells = new Cellule[laby.getHeight()][laby.getWidth()];
        for(int i=0; i < laby.getHeight(); i++){
            for(int j = 0; j< laby.getWidth(); j++){
                if(j%2!=0 || i%2!=0) {
                    cells[i][j] = new Cellule(i, j, true);
                }else{
                    cells[i][j] = new Cellule(i, j, false);
                }
            }
        }
        Random rand = new Random();
        if(rand.nextInt(2)==1){
            cells[laby.getHeight()-1][laby.getWidth()-2] = new Cellule(laby.getHeight()-1, laby.getWidth()-2, false);
        }else{
            cells[laby.getHeight()-2][laby.getWidth()-1] = new Cellule(laby.getHeight()-2, laby.getWidth()-1, false);
        }
        laby.setLabyrinthe(cells);
        cells[0][0].setMur(false);
        laby.setEntree(cells[0][0]);
        cells[laby.getHeight()-1][laby.getWidth()-1].setMur(false);
        laby.setSortie(cells[laby.getHeight()-1][laby.getWidth()-1]);
    }

    @Override
    public Labyrinthe generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs) {
        Labyrinthe laby = new Labyrinthe(height, width, canSeeAll, gm, etape, challenge, obs);
        laby.setPourcentage((int)(pourcentage*100));
        int limite = (int)((pourcentage * (width*height)));
        this.init(laby);
        parcours(laby, limite);
        laby.notifyObserversLabyrinthe();
        laby.notifyObserversDeplacement();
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
        while (!chemin.isEmpty() && cell.getX() != laby.getSortie().getX() && cell.getY() != laby.getSortie().getY()) {
            cell = chemin.peek();
            voisins = listeVoisins(cell, laby, parcouru);
            if(voisins.isEmpty()){
                cell = chemin.remove();
            }else{
                cell = voisins.get(rand.nextInt(voisins.size()));
                getMur(cell, chemin.peek(), laby).setMur(false);
                chemin.push(cell);
                parcouru.add(cell);
            }
        }
    }

    public boolean estBordure(Labyrinthe laby, Cellule cell){
        if(!cell.equals(laby.getSortie())) {
            if (cell.getX() < 0 || cell.getY() < 0 || cell.getX() > laby.getHeight() - 1 || cell.getY() > laby.getWidth() -1) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Cellule> listeVoisins(Cellule cellule, Labyrinthe laby, ArrayList<Cellule> parcouru){
        ArrayList<Cellule> voisins = new ArrayList<>();
        int[][] directions = {{0,2},{2,0},{-2,0},{0,-2}};
        for(int i =0; i< directions.length; i++){
            if(laby.getCellule((cellule.getX() + directions[i][0]), (cellule.getY()) + directions[i][1]) != null && !parcouru.contains(laby.getCellule((cellule.getX() + directions[i][0]), (cellule.getY()) + directions[i][1]))){
                if(!estBordure(laby, laby.getCellule(cellule.getX() + directions[i][0], cellule.getY() + directions[i][1]))){
                    voisins.add(laby.getCellule((cellule.getX() + directions[i][0]), (cellule.getY()) + directions[i][1]));
                }
            }
        }
        return voisins;
    }

    public Cellule getMur(Cellule cell1, Cellule cell2, Labyrinthe laby){
        int x = cell1.getX();
        int y = cell1.getY();
        if(cell1.getX() != cell2.getX()){
            if(cell1.getX()< cell2.getX()){
                x++;
            }else{
                x--;
            }
        }else{
            if(cell1.getY() < cell2.getY()){
                y++;
            }else {
                y--;
            }
        }
         return laby.getCellule(x,y);
    }
}