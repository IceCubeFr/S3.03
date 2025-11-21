package fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration;

import java.util.NoSuchElementException;

public class UnePile <E> {
    private int sommet;
    private final int MAX;
    private final E[] contenu;

    public UnePile(int MAX){
        this.MAX = MAX;
        this.contenu = (E[]) new Object[MAX];
        this.sommet = -1;
    }

    public boolean isFull(){
        return (this.sommet >= this.MAX-1);
    }
    public void push(E elt){
        if(isFull()){
            throw new IllegalStateException();
        }
        contenu[++sommet] = elt;
    }

    public boolean isEmpty(){
        return (this.sommet==-1);
    }

    public E remove(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return contenu[sommet--];
    }

    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return contenu[sommet];
    }

    public E[] getContenu() {
        return contenu;
    }

    public int getSommet() {
        return sommet;
    }

    public int getMAX() {
        return MAX;
    }
}

