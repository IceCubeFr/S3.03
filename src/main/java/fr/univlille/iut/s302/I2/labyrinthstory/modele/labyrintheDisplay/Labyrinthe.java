package fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.GameMode;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.UneFile;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.settings.Bind;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.settings.Settings;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.settings.SettingsObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay.LabyrintheObserver;
import javafx.scene.input.KeyCode;

import java.io.*;
import java.util.*;

public class Labyrinthe implements SettingsObserver {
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
    private ArrayList<LabyrintheObserver> observateurs;

    public static KeyCode top = KeyCode.Z;
    public static KeyCode bottom = KeyCode.S;
    public static KeyCode left = KeyCode.Q;
    public static KeyCode right = KeyCode.D;

    private GameMode gm;
    private int etape;
    private int challenge;

    public static final int MAX_HEIGHT = 34;
    public static final int MAX_WIDTH = 70;

    public Labyrinthe(int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> observateurs){
        Settings.addObserver(this);
        Settings settings = Settings.getInstance();
        Map<Bind, KeyCode> binds = settings.getKeys();
        top = binds.get(Bind.UP);
        bottom = binds.get(Bind.DOWN);
        left = binds.get(Bind.LEFT);
        right = binds.get(Bind.RIGHT);
        this.posX = 0;
        this.posY = 0;
        this.height = height;
        this.width = width;
        this.canSeeAll = canSeeAll;
        this.maxChemin = (height*width) / 2;
        this.minChemin = (height*width) / 4;
        this.labyrinthe = new Cellule[this.height][width];
        this.gm = gm;
        this.etape = etape;
        this.challenge = challenge;
        this.observateurs = observateurs;
    }

    public ArrayList<LabyrintheObserver> getObservateurs() {
        return observateurs;
    }

    public void setPourcentage(int pourcentage) {
        this.pourcentage = pourcentage;
    }

    public int getMinChemin() {
        return minChemin;
    }

    public int getMaxChemin() {
        return maxChemin;
    }

    public void setMinChemin(int minChemin) {
        this.minChemin = minChemin;
    }

    public void setMaxChemin(int maxChemin) {
        this.maxChemin = maxChemin;
    }

    public void setChemin(UneFile<Cellule> chemin) {
        this.chemin = chemin;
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

    public boolean isMoveLegal(int x, int y){return Math.abs(x - this.posX) <= 1 && Math.abs(y - this.posY) <= 1 && (x == this.posX || y == this.posY);}

    public void move(int x, int y){
        if((x < 0 || y < 0 || x >= this.height || y >= this.width) || !this.isMoveLegal(x, y)){return;}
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

    public void notifyObserversLabyrinthe(){
        for(LabyrintheObserver d: observateurs){
            try{
                d.updateLabyrinthe(this);
            }catch(FileNotFoundException e){
                System.out.println("Erreur lors de la mise à jour du labyrinthe.");
            }
        }
    }

    public void notifyObserversDeplacement(){
        for(LabyrintheObserver d: observateurs){
            d.updateDeplacement(this);
        }
    }

    public UneFile<Cellule> getChemin() {return this.chemin;}

    public boolean isCellNotAWall(int x, int y) {
        return this.labyrinthe[x][y] == null || (this.labyrinthe[x][y] != null && !this.labyrinthe[x][y].isMur());
    }

    public void finExec(int score){
        gm.finExec(score, this.etape, this.challenge);
        Settings.removeObserver(this);
    }

    public void setLabyrinthe(Cellule[][] labyrinthe) {
        this.labyrinthe = labyrinthe;
    }

    public void setEntree(Cellule entree) {
        this.entree = entree;
    }

    public void setPosX(int i) {
        this.posX = i;
    }
    public void setPosY(int i) {
        this.posY = i;
    }

    public Cellule[][] getLabyrinthe() {
        return this.labyrinthe;
    }

    public void setSortie(Cellule cellule) {
        this.sortie = cellule;
    }

    @Override
    public void updateBinds(Map<Bind, KeyCode> binds) {
        top = binds.get(Bind.UP);
        bottom = binds.get(Bind.DOWN);
        left = binds.get(Bind.LEFT);
        right = binds.get(Bind.RIGHT);
        updateObserverBinds();
    }

    public void updateObserverBinds() {
        for(LabyrintheObserver d: observateurs){
            d.updateBinds();
        }
    }

    public void tick(int time) {
        gm.tick(time);
    }
}
