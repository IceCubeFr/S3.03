package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.io.FileNotFoundException;
import java.util.*;

public class Labyrinthe {
    private Cellule[][] labyrinthe;
    private int length;
    private int width;
    private boolean canSeeAll;
    private int posX;
    private int posY;
    private ArrayList<Cellule> chemin = new ArrayList<>();
    private Cellule entree;
    private Cellule sortie;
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
    protected void genererContour(){
        for (int l=0;l<this.length;l++){
            this.labyrinthe[l][0] = new Cellule(l, 0, true);
            this.labyrinthe[l][this.width-1] = new Cellule(l, this.width, true);
        }
        for (int w=0; w<this.width; w++){
            this.labyrinthe[0][w] = new Cellule(0, w, true);
            this.labyrinthe[this.length-1][w] = new Cellule(this.length, w, true);
        }
        this.entree = new Cellule(2, 0, false);
        this.labyrinthe[2][0] = entree;
        Random mur = new Random();
        Random sortie = new Random();
        int sort;
        int alea = mur.nextInt(2);
        if(alea == 0){
            sort = sortie.nextInt(this.length);
            this.labyrinthe[sort][this.width] = new Cellule(sort, this.width, false);
        }
        if(alea == 1){
            sort = sortie.nextInt(this.width);
            this.labyrinthe[this.length][sort] = new Cellule(this.length, sort, false);
        }
    }

    protected void cheminAlea(){
        this.chemin.add(this.entree);
        Cellule c = entree;
        Random rand = new Random();
        int alea;
        while((c.getX()!=this.sortie.getX()) && (c.getY()!=this.sortie.getY())){
            alea =  rand.nextInt(4);
            if(alea==0 && c.getX()<this.length){
                c = this.labyrinthe[c.getX()+1][c.getY()];
                this.chemin.add(c);
            }else if(alea==1 && c.getY()!=this.width) {
                c = this.labyrinthe[c.getX()][c.getY() + 1];
                this.chemin.add(c);
            }else if(alea==2 && c.getY()!=0) {
                c = this.labyrinthe[c.getX()][c.getY() - 1];
                this.chemin.add(c);
            }else if(alea==3 && c.getX()!=0) {
                c = this.labyrinthe[c.getX() - 1][c.getY()];
                this.chemin.add(c);
            }
        }
    }
}
