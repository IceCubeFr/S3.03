package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.NoSuchElementException;

public class UneFile<E> {
    private final int MAX;
    private int tete;
    private int queue;
    private int size;
    private E[] contenu;

    private int next(int idx){
        return(idx + 1)% this.MAX;
    }

    public UneFile(int MAX){
        this.MAX =MAX;
        this.contenu = (E[]) new Object[MAX];
        this.tete = 0;
        this.queue = 0;
        this.size = 0;
    }

    public boolean isEmpty(){
        return this.size == 0;
    }

    public boolean isFull(){
        return  this.size == this.MAX;
    }

    public void add(E elt){
        if(this.isFull()){
            throw new IllegalStateException();
        }
        size++;
        contenu[tete] = elt;
        tete = this.next(tete);
    }

    public E remove(){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        this.size--;
        E elt = contenu[queue];
        queue = next(queue);
        return elt;
    }

    public E sommet(){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        return this.contenu[this.queue];
    }

    public int getSize() {
        return size;
    }

    public E[] getContenu() {
        return contenu;
    }

    public int getMAX() {
        return MAX;
    }

    public int getQueue() {
        return queue;
    }

    public int getTete() {
        return tete;
    }

    public boolean contains(E obj){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        for(E elt : contenu){
            if(elt.equals(obj)){
                return true;
            }
        }
        return false;
    }

    public E getElt(int idx){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        return this.contenu[idx];
    }
}
