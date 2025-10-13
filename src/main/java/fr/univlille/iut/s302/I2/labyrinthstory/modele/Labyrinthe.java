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

    public void play(){}

}
