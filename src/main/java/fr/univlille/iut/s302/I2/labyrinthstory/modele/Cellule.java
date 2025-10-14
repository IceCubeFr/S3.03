package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.Objects;

public class Cellule {
    private int x;
    private int y;

    public Cellule(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Cellule(int[] coords){
        this(coords[0], coords[1]);
    }
    
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int[] toArray() {
        return new int[] {x, y};
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cellule cellule = (Cellule) o;
        return getX() == cellule.getX() && getY() == cellule.getY();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getX(), getY());
    }
}
