package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.TextField;

public class MenuView extends Stage {

    protected HBox conteneurPrincipal;

    public MenuView() {
        conteneurPrincipal = new HBox();
        Button libreButton = new Button("Mode libre");
        Button progressButton = new Button("Mode progression");

        conteneurPrincipal.getChildren().addAll(libreButton, progressButton);
        this.setScene(new Scene(conteneurPrincipal));
        this.setTitle("Pixel Art");
        this.show();
    }
}
