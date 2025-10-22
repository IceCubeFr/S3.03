package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Labyrinthe {
    private Cellule[][] labyrinthe;
    private int length;
    private int width;
    private boolean canSeeAll;
    private int posX;
    private int posY;
    private ArrayList<LabyrintheObserver> observateurs = new ArrayList<>();

    public Labyrinthe(int length, int width, boolean canSeeAll){
        this.posX = 0;
        this.posY = 0;
        this.length = length;
        this.width = width;
        this.canSeeAll = canSeeAll;
        this.labyrinthe = new Cellule[length][width];
    }

    public void add(LabyrintheObserver o) {
        observateurs.add(o);
    }

    public void remove(LabyrintheObserver o) {
        observateurs.remove(o);
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public Cellule getCellule(int l, int w) {return labyrinthe[l][w];}

    public boolean isCanSeeAll() {return canSeeAll;}

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }


    public void moov(int x,int y){
        if(x < 0 || y < 0 || x >= this.length || y >= this.width){return;}
        if(!labyrinthe[x][y].isMur()){
            posX = x;
            posY = y;
            notifyObserversDeplacement();
        }
    }

    public void setTestLabyrinthe(){
        for (int l=0;l<length;l++){
            for(int w=0;w<width;w++){
                labyrinthe[l][w] = new Cellule(l,w,false);
            }
        }
        labyrinthe[3][3] = new Cellule(3,3,true);
        labyrinthe[3][4] = new Cellule(3,4,true);

        notifyObserversLabyrinthe();
    }

    protected void notifyObserversLabyrinthe(){
        for(LabyrintheObserver d: observateurs){
            try{
                d.updateLabyrinthe(this);
            }catch(FileNotFoundException e){
                System.out.println("a");
            }
        }
    }

    protected void notifyObserversDeplacement(){
        for(LabyrintheObserver d: observateurs){
            d.updateDeplacement(this);
        }
    }
}
