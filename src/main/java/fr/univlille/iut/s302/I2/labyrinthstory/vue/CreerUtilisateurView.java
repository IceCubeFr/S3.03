package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.InvalidUsernameException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CreerUtilisateurView extends Stage {
    private CreerUtilisateurControleur controleur;
    private BorderPane conteneurPrincipal = new BorderPane();

    public CreerUtilisateurView(){
        HBox header = MenuView.getHeader(this);
        this.conteneurPrincipal.setTop(header);
        VBox content = new VBox();
        content.setAlignment(Pos.CENTER);
        content.setSpacing(10);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);
        HBox pseudoHbox = new HBox();
        pseudoHbox.setAlignment(Pos.CENTER);
        TextField pseudo = new TextField();
        Label pseudoLabel = new Label("Pseudo: ");
        pseudoHbox.getChildren().addAll(pseudoLabel,pseudo);

        Button buttonCreerUtilisateur = new Button("Créer Utilisateur");
        ModeLibreView.setButtonStyle(buttonCreerUtilisateur);
        buttonCreerUtilisateur.setPadding(new Insets(20));
        Label error = new Label("");
        error.setStyle("-fx-text-fill: red;" +
                "-fx-text-alignment: center;");
        buttonCreerUtilisateur.setOnAction(e -> {
            try {
                controleur.creerUtilisateur(pseudo.getText());
                controleur.saveUtilisateur();
                ModeProgressView mpv = new ModeProgressView();
                ModeProgressControleur mpc = new ModeProgressControleur(controleur.getModele(), mpv);
                controleur.getModele().add(mpv);
                this.close();
            } catch (InvalidUsernameException ex) {
                error.setText(ex.getMessage());
            }
        });
        pseudo.setOnAction(e -> {
            try {
                controleur.creerUtilisateur(pseudo.getText());
                controleur.saveUtilisateur();
                ModeProgressView mpv = new ModeProgressView();
                ModeProgressControleur mpc = new ModeProgressControleur(controleur.getModele(), mpv);
                controleur.getModele().add(mpv);
                this.close();
            } catch (InvalidUsernameException ex) {
                error.setText(ex.getMessage());
            }
        });

        this.setOnCloseRequest(e -> {
            MenuView.INSTANCE.showMenu();
        });

        content.getChildren().addAll(pseudoHbox,buttonCreerUtilisateur, error);
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal,500,250));
        this.setResizable(false);
        this.setTitle("Creer utilisateur");
        this.show();
    }

    public void setControleur(CreerUtilisateurControleur controleur){this.controleur=controleur;}
}
