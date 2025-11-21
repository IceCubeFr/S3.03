package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.labyrinthe.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeProgress.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.exceptions.InvalidUsernameException;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.utilisateurManager.Utilisateur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.GameMode;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.LabyGen;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.LabyParfait;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.RandomGen;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeProgress.ModeProgressObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeProgress.ModeProgressView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay.*;

import java.io.*;
import java.util.ArrayList;


/**
 * Gère la progression d'un utilisateur dans le jeu Labyrinth Story.
 * <p>
 * Cette classe permet la création, le chargement et la sauvegarde d'un utilisateur,
 * ainsi que la création et la gestion d'un labyrinthe associé. Elle notifie
 * également les observateurs de tout changement d'état.
 * </p>
 */

public class ModeProgress implements GameMode {
    /** L'utilisateur actuellement chargé. */
    private Utilisateur utilisateur;

    /** Liste des observateurs du mode progression. */
    private ArrayList<ModeProgressObserver> observateurs = new ArrayList<>();
    
    private Labyrinthe labyrinthe;

    private LabyrintheObserver labyView;

    public static final String PROGRESS_IMAGE_PASS = "file:src/main/resources/img/foret.png";

    private LabyrintheControleur labyControleur;

    private int time;


    /**
     * Constructeur du mode progression.
     * <p>
     * Crée le dossier de sauvegarde des utilisateurs s'il n'existe pas encore.
     * </p>
     */
    public ModeProgress(){
        File dossier = new File("data/utilisateur");
        if (!dossier.exists()) {
            boolean ok = dossier.mkdirs();
        }
        this.time = 0;
    }

    public ModeProgress(Utilisateur u){
        this();
        utilisateur = u;
    }

     /**
     * Ajoute un observateur à la liste et le notifie immédiatement.
     *
     * @param o l'observateur à ajouter
     */
    public void add(ModeProgressObserver o) {
        observateurs.add(o);
        notifyObservers();
    }

    /**
     * Supprime un observateur de la liste.
     *
     * @param o l'observateur à retirer
     */
    public void remove(ModeProgressObserver o) {
        observateurs.remove(o);
    }
    /**
     * Charge un utilisateur à partir d'un fichier de sauvegarde.
     *
     * @param uti le nom de l'utilisateur à charger
     */
    public void chargerUtilisateur(String uti) throws IOException, ClassNotFoundException {
        FileInputStream in = new FileInputStream("data/utilisateur/" + uti + ".laby");
        ObjectInputStream oin = new ObjectInputStream(in);
        Utilisateur user = (Utilisateur) oin.readObject();
        utilisateur = user;
        oin.close();
    }

    /**
     * Crée un nouvel utilisateur avec le nom spécifié.
     *
     * @param nom le nom de l'utilisateur
     */
    public void creerUtilisateur(String nom){
        try {
            this.chargerUtilisateur(nom);
            throw new InvalidUsernameException("Cet utilisateur existe déjà!");
        } catch (InvalidUsernameException e) {
            throw e;
        } catch (Exception e) {
            utilisateur = new Utilisateur(nom);
        }
    }

    /**
     * Sauvegarde l'utilisateur courant dans un fichier.
    */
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


    /**
     * Crée un nouveau labyrinthe pour le mode progression.
     *
     * @param h longueur du labyrinthe
     * @param w largeur du labyrinthe
     * @param p pourcentage de murs à générer (entre 0 et 1)
     * @param e mode d'affichage (3 = restreint, autre = normal)
     */
    public void creerLabyrinthe(int h, int w, double p, int e, int challenge, boolean restreintView){
        LabyGen lg;
        if(e >= 3){
            lg = new LabyParfait();
        }else{
            lg = new RandomGen();
        }
        setLabyrinthe(lg.generate(p, h, w, true, this, e, challenge, new ArrayList<LabyrintheObserver>()));
        if(e == 5){
            setLabyView(new LabyRestreintLimiteView(3-challenge));
        }else if(e == 4){
            setLabyView(new LabyLimiteView(3-challenge));
        }else if(restreintView){
            setLabyView(new LabyRestreintView());
        }else{
            setLabyView(new LabyView());
        }
        getLabyrinthe().add(getLabyView());
        setLabyControleur(new LabyrintheControleur(getLabyrinthe(), getLabyView()));
        getLabyView().updateDeplacement(getLabyrinthe());
    }


    /**
     * Charge un labyrinthe à partir d'une sauvegarde.
     * <p>
     * (Méthode non encore implémentée.)
     * </p>
     *
     * @param laby le nom du fichier du labyrinthe
     */
    public void chargerLabyrinthe(String laby){

    }

     /**
     * Renvoie le pseudonyme de l'utilisateur courant.
     *
     * @return le nom de l'utilisateur
     */
    public String getPseudo(){
        return utilisateur.getNom();
    }

    /**
     * Renvoie la liste des étapes associées à l'utilisateur.
     *
     * @return la liste des étapes
     */
    public ArrayList<Etape> getEtapes(){
        return utilisateur.getEtapes();
    }


    /**
     * Renvoie l'étape maximale atteinte par l'utilisateur.
     *
     * @return le numéro de l'étape maximale
     */
    public int getEtapeMax(){
        return utilisateur.getEtapeMax();
    }

    /**
     * Renvoie le score obtenu pour une étape et un défi donnés.
     *
     * @param etape numéro de l'étape (1-indexé)
     * @param challenge numéro du challenge (1-indexé)
     * @return le score correspondant
     */
    public int getScore(int etape,int challenge){
        return utilisateur.getEtapes().get(etape-1).getScore(challenge-1);
    };

    public void setChallengeScore(int etape, int challenge, int score){
        utilisateur.setChallengeScore(etape,challenge,score);
    }

    /**
     * Notifie tous les observateurs d'un changement dans le mode progression.
     */
    protected void notifyObservers(){
        for(ModeProgressObserver d: observateurs){
            d.update(this);
        }
    }

    @Override
    public void finExec(int score, int etape, int challenge) {
        MenuView.INSTANCE.showMenu();
        this.getLabyView().close();
        if(this.utilisateur.getEtapes().get(etape).getScore(challenge) > score || this.utilisateur.getEtapes().get(etape).getScore(challenge) < 0) {
            this.utilisateur.setChallengeScore(etape, challenge, score);
        }
        if(etape == this.utilisateur.getEtapeMax()) {this.utilisateur.setEtapeMax(this.utilisateur.getEtapeMax()+1);}
        saveUtilisateur();
        ModeProgress mp = new ModeProgress(utilisateur);
        ModeProgressView mpv = new ModeProgressView();
        mp.add(mpv);
        ModeProgressControleur mpc = new ModeProgressControleur(mp,mpv);
    }

    @Override
    public String getPicturePath() {
        return PROGRESS_IMAGE_PASS;
    }

    @Override
    public String getName() {
        return "Mode Progress";
    }

    @Override
    public void tick(int time) {
        this.time = time;
    }

    /** Le contrôleur associé au labyrinthe. */
    public LabyrintheControleur getLabyControleur() {
        return labyControleur;
    }

    public void setLabyControleur(LabyrintheControleur labyControleur) {
        this.labyControleur = labyControleur;
    }

    /** La vue du labyrinthe (classique ou restreinte). */
    public LabyrintheObserver getLabyView() {
        return labyView;
    }

    public void setLabyView(LabyrintheObserver labyView) {
        this.labyView = labyView;
    }

    /** Le labyrinthe courant du mode. */
    public Labyrinthe getLabyrinthe() {
        return labyrinthe;
    }

    public void setLabyrinthe(Labyrinthe labyrinthe) {
        this.labyrinthe = labyrinthe;
    }
}
