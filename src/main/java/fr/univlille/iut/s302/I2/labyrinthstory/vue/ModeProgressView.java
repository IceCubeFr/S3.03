package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Difficulty;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Etape;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class ModeProgressView extends Stage implements ModeProgressObserver{
    private ModeProgressControleur controleur;
    private VBox conteneurPrincipal = new VBox();
    private Label pseudoLabel;
    private HBox etapesHbox;
    private VBox challengeVbox;
    private Label facileLabel;
    private Label moyenLabel;
    private Label difficileLabel;

    private int etapeSelected = 1;

    public ModeProgressView(){
        pseudoLabel = new Label("pseudo");
        etapesHbox = new HBox();
        challengeVbox = new VBox();

        HBox facileHbox = new HBox();
        facileLabel = new Label("--");
        Button buttonFacile = new Button("Facile");
        buttonFacile.setOnAction(e ->{
            controleur.creerLabyrinth(10*etapeSelected,10*etapeSelected, Difficulty.EASY.pourcentage,etapeSelected);
        });
        facileHbox.getChildren().addAll(buttonFacile,new Label("Meilleur score : "),facileLabel);

        HBox moyenHbox = new HBox();
        moyenLabel = new Label("--");
        Button buttonMoyen = new Button("Moyen");
        buttonMoyen.setOnAction(e ->{
            controleur.creerLabyrinth(10*etapeSelected,10*etapeSelected, Difficulty.EASY.pourcentage,etapeSelected);
        });
        moyenHbox.getChildren().addAll(buttonMoyen,new Label("Meilleur score : "),moyenLabel);

        HBox difficileHbox = new HBox();
        difficileLabel = new Label("--");
        Button buttonDifficile = new Button("Difficile");
        buttonDifficile.setOnAction(e ->{
            controleur.creerLabyrinth(10*etapeSelected,10*etapeSelected, Difficulty.EASY.pourcentage,etapeSelected);
        });
        difficileHbox.getChildren().addAll(buttonDifficile,new Label("Meilleur score : "),difficileLabel);

        challengeVbox.getChildren().addAll(facileHbox,moyenHbox,difficileHbox);

        conteneurPrincipal.getChildren().addAll(pseudoLabel, etapesHbox,challengeVbox);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Mode Progress");
        this.show();
    }

    public void setControleur(ModeProgressControleur controleur){this.controleur=controleur;}

    public void update(ModeProgress mp){
        pseudoLabel.setText(mp.getPseudo());
        for(Etape etape: mp.getEtapes()){
            int numEtape = etape.getNumEtape();
            Button b = new Button("Etape " + numEtape);
            if(numEtape > mp.getEtapeMax()){
                b.setDisable(true);
            }
            b.setOnAction(e ->{
                etapeSelected = numEtape;
                facileLabel.setText("" + mp.getScore(numEtape,1));
                moyenLabel.setText("" + mp.getScore(numEtape,2));
                difficileLabel.setText("" + mp.getScore(numEtape,3));
            });
            etapesHbox.getChildren().add(b);
        }

    };
}

