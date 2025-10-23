package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Labyrinthe {
    private Cellule[][] labyrinthe;
    private int height;
    private int width;
    private boolean canSeeAll;
    private int posX;
    private int posY;
    private int pourcentage;
    private int minChemin;
    private int maxChemin;
    private UneFile<Cellule> chemin;
    private Cellule entree;
    private Cellule sortie;
    private ArrayList<LabyrintheObserver> observateurs = new ArrayList<>();

    public Labyrinthe(int height, int width, boolean canSeeAll){
        this.posX = 0;
        this.posY = 0;
        this.height = height;
        this.width = width;
        this.canSeeAll = canSeeAll;
        this.maxChemin = (height*width) / 2;
        this.minChemin = (height*width) / 4;
        this.labyrinthe = new Cellule[this.height][width];
    }

    public Cellule getEntree() {return this.entree;}

    public Cellule getSortie() {return this.sortie;}

    public Cellule[][] getCells() {return this.labyrinthe;}

    public int getPourcentage() {return this.pourcentage;}

    public void add(LabyrintheObserver o) {
        observateurs.add(o);
    }

    public void remove(LabyrintheObserver o) {
        observateurs.remove(o);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public Cellule getCellule(int h, int w) {
        if(h < 0 || h >= this.getHeight() || w < 0 || w >= this.getWidth()) {return null;}
        return labyrinthe[h][w];
    }

    public boolean isCanSeeAll() {return canSeeAll;}

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }


    public void move(int x, int y){
        if(x < 0 || y < 0 || x >= this.height || y >= this.width){return;}
        if(!labyrinthe[x][y].isMur()){
            posX = x;
            posY = y;
            notifyObserversDeplacement();
        }
    }

    public void setTestLabyrinthe(){
        for (int l = 0; l< height; l++){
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
                System.out.println("Erreur lors de la mise à jour du labyrinthe.");
            }
        }
    }

    protected void notifyObserversDeplacement(){
        for(LabyrintheObserver d: observateurs){
            d.updateDeplacement(this);
        }
    }

    /**
    protected void genererContour(){
        for (int l = 0; l<this.height; l++){
            this.labyrinthe[l][0] = new Cellule(l, 0, true);
            this.labyrinthe[l][this.width-1] = new Cellule(l, this.width-1, true);
        }
        for (int w=0; w<this.width; w++){
            this.labyrinthe[0][w] = new Cellule(0, w, true);
            this.labyrinthe[this.height -1][w] = new Cellule(this.height-1, w, true);
        }
        this.entree = new Cellule(2, 0, false);
        this.labyrinthe[2][0] = entree;
        Random mur = new Random();
        Random sortie = new Random();
        int sort;
        int alea = mur.nextInt(2);
        if(alea == 0){
            sort = sortie.nextInt(this.height);
            this.sortie = new Cellule(sort, this.width-1, false);
            this.labyrinthe[sort][this.width-1] = this.sortie;
        } else {
            sort = sortie.nextInt(this.width);
            this.sortie = new Cellule(this.height-1, sort, false);
            this.labyrinthe[this.height-1][sort] = this.sortie;
        }
    }
     **/

    public void cheminAlea(){
        this.chemin = new UneFile<Cellule>(this.maxChemin);
        this.chemin.add(this.entree);
        Cellule c = this.entree;
        Random rand = new Random();
        int alea;
        while(((c.getX()!=this.sortie.getX()) || (c.getY()!=this.sortie.getY())) && (this.chemin.getSize() < this.maxChemin || this.chemin.getSize() < this.minChemin)){
            alea =  rand.nextInt(4);
            if(alea==0 && c.getX()<this.height-1){
                c = new Cellule(c.getX()+1, c.getY(), false);
                this.labyrinthe[c.getX()][c.getY()] = c;
                this.chemin.add(c);
            }else if(alea==1 && c.getY()<this.width-1) {
                c = new Cellule(c.getX(), c.getY()+1, false);
                this.labyrinthe[c.getX()][c.getY()] = c;
                this.chemin.add(c);
            }else if(alea==2 && c.getX()>0) {
                c = new Cellule(c.getX()-1, c.getY(), false);
                this.labyrinthe[c.getX()][c.getY()] = c;
                this.chemin.add(c);
            }else if(alea==3 && c.getY()>0) {
                c = new Cellule(c.getX(), c.getY()-1, false);
                this.labyrinthe[c.getX()][c.getY()] = c;
                this.chemin.add(c);
            }
        }
        if(this.maxChemin == this.chemin.getSize()) {
            Cellule cell = this.chemin.getElt(this.maxChemin-1);
            this.sortie = cell;
        }
    }

    public void entreeSortie(){
        this.entree = new Cellule(2, 0, false);
        this.posX = 2;
        this.posY = 0;
        this.labyrinthe[2][0] = entree;
        Random mur = new Random();
        Random sortie = new Random();
        int sort;
        int alea = mur.nextInt(2);
        if(alea == 0){
            sort = sortie.nextInt(this.height);
            this.sortie = new Cellule(sort, this.width-1, false);
            this.labyrinthe[sort][this.width-1] = this.sortie;
        } else {
            sort = sortie.nextInt(this.width);
            this.sortie = new Cellule(this.height-1, sort, false);
            this.labyrinthe[this.height-1][sort] = this.sortie;
        }
    }

    public boolean isCellNotAWall(int x, int y) {
        return this.labyrinthe[x][y] == null || (this.labyrinthe[x][y] != null && !this.labyrinthe[x][y].isMur());
    }

    public int getNbCellFree() {
        int free = 0;
        for(int i = 0; i < this.getHeight(); i++){
            for(int j = 0; j < this.getWidth(); j++){
                if(this.labyrinthe[i][j] == null || (!this.labyrinthe[i][j].isMur() && !this.chemin.contains(this.labyrinthe[i][j]))){
                    free++;
                }
            }
        }
        return free;
    }

    public void genererLabyrinthe(int pourcentage){
        this.labyrinthe = new Cellule[this.height][width];
        this.entreeSortie();
        this.cheminAlea();
        this.pourcentage = pourcentage;
        int limite = Math.min((pourcentage * (this.width*this.height) )/100, this.getNbCellFree());
        int nbWalls = 0;
        Random alea = new Random();
        int x = 0;
        int y = 0;
        while(nbWalls < limite){
            if (!this.chemin.contains(this.labyrinthe[x][y])) {
                if (alea.nextInt(2) == 1 && this.isCellNotAWall(x, y)) {
                    this.labyrinthe[x][y] = new Cellule(x, y, true);
                    nbWalls++;
                }
            }
            y++;
            if(y == this.getWidth()){
                y = 0;
                x++;
                if(x == this.getHeight()){
                    x = 0;
                }
            }
        }
        for(int h = 0; h < this.getHeight(); h++){
            for(int l = 0; l < this.getWidth(); l++){
                if(this.labyrinthe[h][l] == null){
                    this.labyrinthe[h][l] = new Cellule(h, l, false);
                }
            }
        }
        notifyObserversLabyrinthe();
    }
}
