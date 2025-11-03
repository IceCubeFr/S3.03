package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.io.Serializable;
import java.util.Objects;

public class Cellule implements Serializable {
    private int x;
    private int y;
    private boolean Mur;

    public Cellule(int x, int y,boolean Mur) {
        this.x = x;
        this.y = y;
        this.Mur = Mur;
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
    public boolean isMur() {return Mur;}

<<<<<<< HEAD
    public Cellule setMur(boolean mur) {
        Mur = mur;
        return this;
    }

=======
    public void setMur(boolean mur) {
        this.Mur = mur;
    }


>>>>>>> 41447e7 (dev ::Adding setter for Cellule, Add New Algo For genLaby)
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
