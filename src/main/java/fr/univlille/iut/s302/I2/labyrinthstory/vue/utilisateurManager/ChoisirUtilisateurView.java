package fr.univlille.iut.s302.I2.labyrinthstory.vue.utilisateurManager;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager.CreerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class ChoisirUtilisateurView extends BorderPane {
    private ChoisirUtilisateurControleur controleur;
    private Font font;

    public ChoisirUtilisateurView(){
        font = new Font(20);
        HBox content = new HBox();
        content.setAlignment(Pos.CENTER);
        content.setSpacing(30);
        Button buttonNouvelUtilisateur = new Button("Nouvel utilisateur");
        ModeLibreView.setButtonStyle(buttonNouvelUtilisateur);
        buttonNouvelUtilisateur.setPadding(new Insets(20));
        buttonNouvelUtilisateur.setOnAction(e -> {
            CreerUtilisateurView cuv = new CreerUtilisateurView();
            CreerUtilisateurControleur cuc = new CreerUtilisateurControleur(controleur.getModele(), cuv);
        });
        buttonNouvelUtilisateur.setFont(font);
        buttonNouvelUtilisateur.setPrefWidth(300);

        Button buttonChargerUtilisateur = new Button("Charger utilisateur");
        ModeLibreView.setButtonStyle(buttonChargerUtilisateur);
        buttonChargerUtilisateur.setPadding(new Insets(20));
        buttonChargerUtilisateur.setOnAction(e -> {
            ChargerUtilisateurView cuv = new ChargerUtilisateurView();
            ChargerUtilisateurControleur cuc = new ChargerUtilisateurControleur(controleur.getModele(), cuv);
        });
        buttonChargerUtilisateur.setFont(font);
        buttonChargerUtilisateur.setPrefWidth(300);

        content.getChildren().addAll(buttonNouvelUtilisateur,buttonChargerUtilisateur);
        this.setCenter(content);
        MenuView.INSTANCE.conteneurPrincipal.setCenter(this);
    }

    public void setControleur(ChoisirUtilisateurControleur controleur){this.controleur=controleur;}
}
