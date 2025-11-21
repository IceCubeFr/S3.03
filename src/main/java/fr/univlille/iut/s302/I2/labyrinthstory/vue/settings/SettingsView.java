package fr.univlille.iut.s302.I2.labyrinthstory.vue.settings;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.settings.Bind;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.settings.Settings;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.File;
import java.util.Map;
import java.util.Scanner;

public class SettingsView extends Stage {
    private final Settings settings = Settings.getInstance();
    public final static String CREDITS_PATH = "src/main/resources/texts/credits.txt";

    public SettingsView(){
        VBox root = new VBox();
        root.setSpacing(10);
        Label title = new Label("Paramètres");
        title.setFont(new Font(24));
        Label sect1 = new Label("Modifiez les touches de déplacement ici");
        sect1.setFont(new Font(20));
        root.getChildren().addAll(title, sect1);
        Map<Bind, KeyCode> keys = settings.getKeys();
        Bind[] touches = Bind.values();
        for(Bind entry : touches){
            HBox hBox = new HBox();
            hBox.setSpacing(10);
            hBox.setAlignment(Pos.CENTER);
            Label bind  = new Label(entry + " : " +  keys.get(entry));
            Button button = new Button("Modifier");
            button.setOnAction(e -> {
                setNewEntry(entry, keys.get(entry));
                this.close();
            });
            ModeLibreView.setButtonStyle(button);
            hBox.getChildren().addAll(bind,button);
            root.getChildren().add(hBox);
        }
        Label sect2 = new Label("Crédits");
        sect2.setFont(new Font(20));
        StringBuilder sb = new StringBuilder();
        try {
            File doc = new File(CREDITS_PATH);
            Scanner obj = new Scanner(doc);
            while (obj.hasNextLine()) sb.append(obj.nextLine() + "\n");
        } catch(Exception e) {
            sb.append("Jeu développé avec amour par des personnes respectables");
        }
        Label credits = new Label(sb.toString());
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(sect2,credits);
        Scene sc =  new Scene(root, 600, 600);
        this.setScene(sc);
        this.show();
    }

    public void setNewEntry(Bind key, KeyCode old) {
        KeyCode newKey = null;
        Stage stg = new Stage();
        VBox root = new VBox();
        Label title  = new Label(key + " - Ancienne touche : " + old);
        Label desc = new Label("Appuyez sur la nouvelle touche");
        HBox buttons = new HBox();
        Button cancel = new Button("Annuler");
        cancel.setOnAction(e -> {
            settings.setBind(key, old);
            stg.close();
            SettingsView sv = new SettingsView();
        });
        Button confirm = new Button("Valider");
        confirm.setDisable(true);
        buttons.getChildren().addAll(cancel, confirm);
        buttons.setSpacing(10);
        buttons.setAlignment(Pos.CENTER);
        ModeLibreView.setButtonStyle(cancel);
        ModeLibreView.setButtonStyle(confirm);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(title,desc,buttons);
        root.setSpacing(10);
        Scene sc = new Scene(root, 500, 200);
        sc.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                stg.close();
                SettingsView sv = new SettingsView();
            }
            desc.setText("Nouvelle touche : " + e.getCode());
            confirm.setDisable(false);
            confirm.setOnAction(ev -> {
                settings.setBind(key, e.getCode());
                stg.close();
                SettingsView sv = new SettingsView();
            });
        });
        stg.setScene(sc);
        stg.show();
    }
}
