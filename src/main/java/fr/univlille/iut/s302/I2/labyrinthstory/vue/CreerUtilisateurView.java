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
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CreerUtilisateurView extends BorderPane {
    private CreerUtilisateurControleur controleur;
    private Font font;

    public CreerUtilisateurView(){
        font = new Font(20);
        VBox content = new VBox();
        content.setAlignment(Pos.CENTER);
        content.setSpacing(10);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);
        HBox pseudoHbox = new HBox();
        pseudoHbox.setAlignment(Pos.CENTER);
        TextField pseudo = new TextField();
        pseudo.setFont(font);
        Label pseudoLabel = new Label("Pseudo: ");
        pseudoLabel.setFont(font);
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
            } catch (InvalidUsernameException ex) {
                error.setText(ex.getMessage());
            }
        });
        buttonCreerUtilisateur.setFont(font);
        buttonCreerUtilisateur.setPrefWidth(300);

        pseudo.setOnAction(e -> {
            try {
                controleur.creerUtilisateur(pseudo.getText());
                controleur.saveUtilisateur();
                ModeProgressView mpv = new ModeProgressView();
                ModeProgressControleur mpc = new ModeProgressControleur(controleur.getModele(), mpv);
                controleur.getModele().add(mpv);
            } catch (InvalidUsernameException ex) {
                error.setText(ex.getMessage());
            }
        });

        content.getChildren().addAll(pseudoHbox,buttonCreerUtilisateur, error);
        this.setCenter(content);
        MenuView.INSTANCE.conteneurPrincipal.setCenter(this);
    }

    public void setControleur(CreerUtilisateurControleur controleur){this.controleur=controleur;}
}
