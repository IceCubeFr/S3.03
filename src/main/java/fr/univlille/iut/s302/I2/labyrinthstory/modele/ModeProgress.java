package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressView;

import java.io.*;
import java.util.ArrayList;

public class ModeProgress {
    private Utilisateur utilisateur;
    private ArrayList<ModeProgressObserver> observateurs = new ArrayList<>();
    protected Labyrinthe labyrinthe;
    protected LabyView labyView;
    protected LabyrintheControleur labyControleur;

    public ModeProgress(){
        File dossier = new File("data/utilisateur");
        if (!dossier.exists()) {
            boolean ok = dossier.mkdirs();
        }
    }

    public void add(ModeProgressObserver o) {
        observateurs.add(o);
        notifyObservers();
    }

    public void remove(ModeProgressObserver o) {
        observateurs.remove(o);
    }

    public void chargerUtilisateur(String uti){
        try{
            FileInputStream in = new FileInputStream("data/utilisateur/" + uti + ".laby");
            ObjectInputStream oin = new ObjectInputStream(in);
            Utilisateur user = (Utilisateur) oin.readObject();
            utilisateur = user;
            oin.close();
        }catch (IOException e){
            e.printStackTrace();
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }

    }

    public void creerUtilisateur(String nom){
        utilisateur = new Utilisateur(nom);
    }

    public void saveUtilisateur(){
        try{
            FileOutputStream out = new FileOutputStream("data/utilisateur/"+utilisateur.getNom()+".laby");
            ObjectOutputStream oout = new ObjectOutputStream(out);
            oout.writeObject(utilisateur);
            oout.flush();
            oout.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public void creerLabyrinthe(int l, int w, double p){
        labyrinthe = new Labyrinthe(l,w,true);
        labyrinthe.genererLabyrinthe((int)(p*100));
        labyView = new LabyView();
        labyrinthe.add(labyView);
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
