package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.TextField;

public class MenuView extends Stage {

    protected HBox conteneurPrincipal;

    public MenuView() {
        conteneurPrincipal = new HBox();
        Button libreButton = new Button("Mode libre");
        libreButton.setOnAction(e -> {
            Labyrinthe labyrinth = new Labyrinthe(10,10,true);
            LabyView labyView = new LabyView();
            labyrinth.add(labyView);
            labyrinth.setTestLabyrinthe();
            LabyrintheControleur labyControleur = new LabyrintheControleur(labyrinth,labyView);
        });
        Button progressButton = new Button("Mode progression");

        conteneurPrincipal.getChildren().addAll(libreButton, progressButton);
        this.setScene(new Scene(conteneurPrincipal));
        this.setTitle("Menu");
        this.show();
    }
}
