package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Labyrinthe {
    private Set<Cellule> walls;
    private int length;
    private int width;
    private boolean canSeeAll;
    private int posX = 0;
    private int posY = 0;

    public Labyrinthe(int length, int width, boolean canSeeAll){
        this.length = length;
        this.width = width;
        this.canSeeAll = canSeeAll;
        this.walls = new HashSet<Cellule>();
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public Set<Cellule> getWalls() {return walls;}

    public boolean isCanSeeAll() {return canSeeAll;}

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public void goUp(){

    }

    public void goDown(){

    }

    public void goRight(){

    }

    public void goLeft(){

    }
}
