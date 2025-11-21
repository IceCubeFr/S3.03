package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes;

public interface GameMode {

    /**
     * Méthode éxécutée à la fin d'un labyrinthe (lorsque le joueur atteint la sortie)
     * @param score Score obtenu
     * @param etape Numéro de l'étape validée (-1 si le mode n'est pas mode progression)
     * @param challenge Numéro correspondant à la difficulté de l'étape terminée
     */
    public void finExec(int score, int etape, int challenge);

    /**
     * Renvoie le chemin vers l'image d'illustration qui sera affichée dans le menu principal
     * @return Chemin vers l'image illustrant le mode de jeu
     */
    public String getPicturePath();

    /**
     * Renvoie le nom du mode de jeu qui sera affiché dans le menu principal
     * @return Nom du mode de jeu
     */
    public String getName();

    public void tick(int time);
}
