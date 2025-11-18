package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import javafx.scene.input.KeyCode;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

import static javafx.scene.input.KeyCode.*;

public class Settings {
    private KeyCode right;
    private KeyCode left;
    private KeyCode up;
    private KeyCode down;

    public Settings() {
        this.right = D;
        this.left = Q;
        this.up = Z;
        this.down = S;
    }

    public Map<String, KeyCode> getKeys() {
        Map<String, KeyCode> keys = new HashMap<>();
        keys.put("Droite", right);
        keys.put("Gauche", left);
        keys.put("Haut", up);
        keys.put("Bas", down);
        return keys;
    }

    public static Settings getInstance() {
        try {
            FileInputStream in = new FileInputStream("data/settings/default.settings");
            ObjectInputStream oin = new ObjectInputStream(in);
            Settings sets = (Settings) oin.readObject();
            oin.close();
            return sets;
        } catch (Exception e) {
            return new Settings();
        }
    }

    public void saveSettings() {
        try {
            FileOutputStream out = new FileOutputStream("data/settings/default.settings");
            ObjectOutputStream oout = new ObjectOutputStream(out);
            oout.writeObject(this);
            oout.close();
        } catch (Exception e) {
            System.out.println("Sauvegarde impossible");
        }
    }
}
