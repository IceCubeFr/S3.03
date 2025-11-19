package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class ChoisirUtilisateurView extends Stage {
    private ChoisirUtilisateurControleur controleur;
    private BorderPane conteneurPrincipal = new BorderPane();

    public ChoisirUtilisateurView(){
        HBox header = MenuView.getHeader(this);
        conteneurPrincipal.setTop(header);
        HBox content = new HBox();
        content.setAlignment(Pos.CENTER);
        content.setSpacing(30);
        Button buttonNouvelUtilisateur = new Button("Nouvel utilisateur");
        ModeLibreView.setButtonStyle(buttonNouvelUtilisateur);
        buttonNouvelUtilisateur.setPadding(new Insets(20));
        buttonNouvelUtilisateur.setOnAction(e -> {
            CreerUtilisateurView cuv = new CreerUtilisateurView();
            CreerUtilisateurControleur cuc = new CreerUtilisateurControleur(controleur.getModele(), cuv);
            this.close();
        });

        Button buttonChargerUtilisateur = new Button("Charger utilisateur");
        ModeLibreView.setButtonStyle(buttonChargerUtilisateur);
        buttonChargerUtilisateur.setPadding(new Insets(20));
        buttonChargerUtilisateur.setOnAction(e -> {
            ChargerUtilisateurView cuv = new ChargerUtilisateurView();
            ChargerUtilisateurControleur cuc = new ChargerUtilisateurControleur(controleur.getModele(), cuv);
            this.close();
        });

        this.setOnCloseRequest(e -> {
            MenuView.INSTANCE.showMenu();
        });

        content.getChildren().addAll(buttonNouvelUtilisateur,buttonChargerUtilisateur);
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal,500,200));
        this.setResizable(false);
        this.setTitle("Utilisateur");
        this.show();
    }

    public void setControleur(ChoisirUtilisateurControleur controleur){this.controleur=controleur;}
}
