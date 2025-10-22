package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressView;

import java.util.ArrayList;

public class ModeProgress {
    private Utilisateur utilisateur;
    private ArrayList<ModeProgressObserver> observateurs = new ArrayList<>();

    public void add(ModeProgressObserver o) {
        observateurs.add(o);
        notifyObservers();
    }

    public void remove(ModeProgressObserver o) {
        observateurs.remove(o);
    }

    public void chargerUtilisateur(String uti){

    }

    public void creerUtilisateur(String nom){
        utilisateur = new Utilisateur(nom);
    }

    public void saveUtilisateur(){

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

    protected void notifyObservers(){
        for(ModeProgressObserver d: observateurs){
            d.update(this);
        }
    }
}
