package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ModeLibreView extends Stage {
    protected ModeLibreControleur controleur;
    protected HBox conteneurPrincipal = new HBox();;
    protected Button buttonCreerLaby = new Button("Creer labyrinthe");
    protected Spinner spinnerLenght = new Spinner(10,200,0);
    protected Spinner spinnerWidth = new Spinner(10,200,0);
    protected Slider sliderPourcentage = new Slider(0.0,1.0,0.0);

    public ModeLibreView() {
        buttonCreerLaby.setOnAction(e -> {
            controleur.setValues((int) spinnerLenght.getValue(),(int) spinnerWidth.getValue(),sliderPourcentage.getValue());
            controleur.creerLabyrinth();
        });
        conteneurPrincipal.getChildren().addAll(spinnerLenght,spinnerWidth,sliderPourcentage,buttonCreerLaby);
        this.setScene(new Scene(conteneurPrincipal,600,100));
        this.setFullScreen(false);
        this.setTitle("Labyrinth");
        this.show();
    }

    public void setControleur(ModeLibreControleur controleur){this.controleur=controleur;}

    public void update(ModeLibre modeLibre){
        spinnerLenght.increment(modeLibre.getL());
        spinnerWidth.increment(modeLibre.getW());
        sliderPourcentage.setValue(modeLibre.getP());
    }
}
