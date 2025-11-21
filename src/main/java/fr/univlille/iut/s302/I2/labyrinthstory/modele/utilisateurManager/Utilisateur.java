package fr.univlille.iut.s302.I2.labyrinthstory.modele.utilisateurManager;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.exceptions.InvalidUsernameException;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.Etape;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Represents a user in the Labyrinth Story application.
 * A user has a unique ID, a name, a score, and a list of {@link Etape} objects
 * representing their progress through the game.
 */
public class Utilisateur implements Serializable {
    private final int ID;
    private String nom;
    private int score;
    private int etapeMax;
    private static int cpt = 1;
    private static final String AUTHORIZED_CHARS = "abcdefghijklmnopqrstuvwxyz 'éêèàç1234567890";

    private ArrayList<Etape> etapes;

    private boolean checkChars(String username) {
        for(int i = 0; i < username.length(); i++) {
            if(!AUTHORIZED_CHARS.contains("" + username.charAt(i))) {
                return false;
            }
        }
        return true;
    }


    /**
     * Constructs a new {@code Utilisateur} with the given name.
     * Initializes the user's steps and assigns a unique ID.
     *
     * @param nom the name of the user
     */
    public Utilisateur(String nom) {
        this.ID = cpt;
        this.score = 0;
        this.etapeMax = 0;
        String check = nom.toLowerCase();
        if("".equals(check)) {
            throw new InvalidUsernameException("Le pseudo ne doit pas être vide!");
        }
        if(nom.length() > 24) {
            throw new InvalidUsernameException("Le nom d'utilisateur ne doit pas excéder 24 caractères");
        }
        if(!checkChars(check)) {
            throw new InvalidUsernameException("Le nom contient des caractères interdits.\nCaractères autorisés : \"" + AUTHORIZED_CHARS + "\"");
        }
        this.nom = nom;
        etapes = new ArrayList<>();
        for(int i = 1; i <= 6; i++){
            etapes.add(new Etape(i));
        }
        cpt++;
    }

    /**
     * Returns the unique ID of the user.
     *
     * @return the user ID
     */
    public int getID() {
        return ID;
    }


      /**
     * Returns the user's name.
     *
     * @return the user's name
     */
    public String getNom() {
        return nom;
    }

    /**
     * Returns the user's score.
     *
     * @return the user's score
     */
    public int getScore() {
        int score = 0;
        for(int i = 0; i < this.getEtapes().size(); i++){
            for(int j = 0; j < 3; j++) {
                if(this.getEtapes().get(i).getScore(j) > 0) {
                    score = this.getEtapes().get(i).getScore(j);
                }
            }
        }
        return score;
    }


   /**
     * Returns the maximum stage the user has reached.
     *
     * @return the maximum stage number
     */
    public int getEtapeMax() {
        return etapeMax;
    }

        /**
     * Returns the list of steps associated with the user.
     *
     * @return the list of {@link Etape}
     */
    public ArrayList<Etape> getEtapes() {
        return etapes;
    }

    /**
     * Sets the user's name.
     *
     * @param nom the new name
     */
    public void setNom(String nom) {
        this.nom = nom;
    }


    /**
     * Sets the user's score.
     *
     * @param score the new score
     */
    public void setScore(int score) {
        this.score = score;
    }


    /**
     * Sets the maximum stage the user has reached.
     *
     * @param etapeMax the new maximum stage
     */
    public void setEtapeMax(int etapeMax) {
        this.etapeMax = etapeMax;
    }

    public void setChallengeScore(int etape,int challenge,int score){
        etapes.get(etape).setChallengeScore(challenge,score);
    }
}
