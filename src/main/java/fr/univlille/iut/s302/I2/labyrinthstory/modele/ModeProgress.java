package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressView;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ModeProgress {
    private Utilisateur utilisateur;
    private ArrayList<ModeProgressObserver> observateurs = new ArrayList<>();
    protected Labyrinthe labyrinthe;
    protected LabyView labyView;
    protected LabyrintheControleur labyControleur;

    public void add(ModeProgressObserver o) {
        observateurs.add(o);
        notifyObservers();
    }

    public void remove(ModeProgressObserver o) {
        observateurs.remove(o);
    }

    public void chargerUtilisateur(String uti) throws IOException, ClassNotFoundException{
        FileInputStream in = new FileInputStream(uti + ".txt");
        ObjectInputStream oin = new ObjectInputStream(in);
        Utilisateur user = (Utilisateur) oin.readObject();
        utilisateur = user;
        oin.close();
    }

    public void creerUtilisateur(String nom){
        utilisateur = new Utilisateur(nom);
    }

    public void saveUtilisateur(Utilisateur uti)throws IOException{
        FileOutputStream out = new FileOutputStream(uti.getNom()+".txt");
        ObjectOutputStream oout = new ObjectOutputStream(out);
        oout.writeObject(uti);
        oout.flush();
        oout.close();
    }

    public void creerLabyrinthe(int l, int w, double p){
        labyrinthe = new Labyrinthe(l,w,true);
        labyrinthe.genererLabyrinthe((int)(p*100));
        labyView = new LabyView();
        labyrinthe.add(labyView);
        labyrinthe.setTestLabyrinthe();
        labyControleur = new LabyrintheControleur(labyrinthe,labyView);
    }

    public void chargerLabyrinthe(String laby){

    }

    public String getPseudo(){
        return utilisateur.getNom();
    }

    public ArrayList<Etape> getEtapes(){
        return utilisateur.getEtapes();
    }

    public int getEtapeMax(){
        return utilisateur.getEtapeMax();
    }

    public int getScore(int etape,int challenge){
        return utilisateur.getEtapes().get(etape-1).getScore(challenge-1);
    };

    protected void notifyObservers(){
        for(ModeProgressObserver d: observateurs){
            d.update(this);
        }
    }
}
