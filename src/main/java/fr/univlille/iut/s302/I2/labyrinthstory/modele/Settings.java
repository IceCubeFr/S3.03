package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import javafx.scene.input.KeyCode;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

import static javafx.scene.input.KeyCode.*;

public class Settings implements Serializable {
    private Map<Bind, KeyCode> binds;

    public Settings() {
        this.binds = new HashMap<>();
        this.binds.put(Bind.UP, Z);
        this.binds.put(Bind.DOWN, S);
        this.binds.put(Bind.LEFT, Q);
        this.binds.put(Bind.RIGHT, D);
    }

    public Map<Bind, KeyCode> getKeys() {
        return this.binds;
    }

    public void setBind(Bind bind, KeyCode code) {
        this.binds.put(bind, code);
        this.saveSettings();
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
