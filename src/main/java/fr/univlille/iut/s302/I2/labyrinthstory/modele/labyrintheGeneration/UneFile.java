package fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration;

import java.util.NoSuchElementException;

/**
 * Représente une file (queue) circulaire générique de taille fixe.
 * Permet d'ajouter et de retirer des éléments selon le principe FIFO (First In, First Out).
 *
 * @param <E> le type des éléments contenus dans la file
 */
public class UneFile<E> {
    /** Capacité maximale de la file. */
    private final int MAX;
    /** Indice de la tête (position du prochain ajout). */
    private int tete;
    /** Indice de la queue (position du prochain retrait). */
    private int queue;
    /** Nombre actuel d'éléments dans la file. */
    private int size;
    /** Tableau contenant les éléments de la file. */
    private E[] contenu;

    /**
     * Calcule l'indice suivant en tenant compte du caractère circulaire de la file.
     *
     * @param idx indice courant
     * @return l'indice suivant dans la file
     */
    private int next(int idx) {
        return (idx + 1) % this.MAX;
    }

    /**
     * Construit une nouvelle file vide de capacité donnée.
     *
     * @param MAX capacité maximale de la file
     */
    public UneFile(int MAX) {
        this.MAX = MAX;
        this.contenu = (E[]) new Object[MAX];
        this.tete = 0;
        this.queue = 0;
        this.size = 0;
    }

    /**
     * Vérifie si la file est vide.
     *
     * @return {@code true} si la file est vide, sinon {@code false}
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Vérifie si la file est pleine.
     *
     * @return {@code true} si la file est pleine, sinon {@code false}
     */
    public boolean isFull() {
        return this.size == this.MAX;
    }

    /**
     * Ajoute un élément à la file.
     *
     * @param elt élément à ajouter
     * @throws IllegalStateException si la file est pleine
     */
    public void add(E elt) {
        if (this.isFull()) {
            throw new IllegalStateException();
        }
        size++;
        contenu[tete] = elt;
        tete = this.next(tete);
    }

    /**
     * Retire et renvoie l'élément en tête de la file.
     *
     * @return l'élément retiré
     * @throws NoSuchElementException si la file est vide
     */
    public E remove() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        this.size--;
        E elt = contenu[queue];
        queue = next(queue);
        return elt;
    }

    /**
     * Renvoie l'élément en tête de la file sans le retirer.
     *
     * @return l'élément en têimport fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLibre.ModeLibre;te
     * @throws NoSuchElementException si la file est vide
     */
    public E sommet() {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.contenu[this.queue];
    }

    /**
     * Renvoie le nombre d'éléments actuellement dans la file.
     *
     * @return la taille de la file
     */
    public int getSize() {
        return size;
    }

    /**
     * Renvoie le tableau sous-jacent contenant les éléments.
     *
     * @return le tableau des éléments
     */
    public E[] getContenu() {
        return contenu;
    }

    /**
     * Renvoie la capacité maximale de la file.
     *
     * @return la taille maximale
     */
    public int getMAX() {
        return MAX;
    }

    /**
     * Renvoie l'indice de la queue (prochain retrait).
     *
     * @return l'indice de la queue
     */
    public int getQueue() {
        return queue;
    }

    /**
     * Renvoie l'indice de la tête (prochain ajout).
     *
     * @return l'indice de la tête
     */
    public int getTete() {
        return tete;
    }

    /**
     * Vérifie si un élément donné est présent dans la file.
     *
     * @param obj élément à rechercher
     * @return {@code true} si l'élément est présent, sinon {@code false}
     * @throws NoSuchElementException si la file est vide
     */
    public boolean contains(E obj) {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        for (E elt : contenu) {
            if (elt != null && elt.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Renvoie l'élément à une position donnée dans le tableau interne.
     *
     * @param idx indice de l'élément à obtenir
     * @return l'élément à l'indice donné
     * @throws NoSuchElementException si la file est vide
     */
    public E getElt(int idx) {
        if (this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.contenu[idx];
    }
}
