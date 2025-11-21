package fr.univlille.iut.s302.I2.labyrinthstory.modele.musics;

import javazoom.jl.player.Player;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A simple MP3 audio player.
 * <p>
 * This class randomly selects MP3 files from a directory and plays them.
 * It can play once or continuously in a loop. Playback runs in a background
 * thread so it does not block the main program or JavaFX UI.
 * </p>
 */
public class AudioPlayer {

    private static final List<AudioPlayer> players = new ArrayList<>();
    private final File directory;
    private boolean isPlaying = false;
    private boolean loop = false;
    private Thread playThread;
    private Player player;

    /**
     * Creates a new {@code AudioPlayer} that reads MP3 files from a directory.
     *
     * @param folderPath the path to the directory containing MP3 files
     * @throws IllegalArgumentException if the path is not a valid directory
     */
    public AudioPlayer(String folderPath) {
        this.directory = new File(folderPath);
        if (!directory.exists()) {
            throw new IllegalArgumentException("Invalid directory: " + folderPath);
        }
    }

    public static void stopAllSounds() {
        for (AudioPlayer player : players) {
            player.stop(false);
        }
        players.clear();
    }

    public static boolean isAudioPlaying() {
        return !players.isEmpty();
    }

    /**
     * Plays a random MP3 file once.
     * Does nothing if a sound is already playing.
     */
    public void play() {
        if (isPlaying) return;
        loop = false;
        startPlayback();
    }

    /**
     * Plays random MP3 files continuously in a loop.
     * Does nothing if a sound is already playing.
     */
    public void playLoop() {
        if (isPlaying) return;
        loop = true;
        startPlayback();
    }

    /**
     * Starts the playback thread that handles audio streaming.
     * Randomly selects a file and plays it in the background.
     */
    private void startPlayback() {
        File[] mp3Files;
        if (directory.isDirectory()) {
            mp3Files = directory.listFiles((dir, name) -> name.toLowerCase().endsWith(".mp3"));
        } else {
            mp3Files = new File[]{directory};
        }
        if (mp3Files == null || mp3Files.length == 0) {
            System.err.println("[AudioPlayer] No MP3 files found in " + directory.getAbsolutePath());
            return;
        }
        players.add(this);
        playThread = new Thread(() -> {
            Random random = new Random();
            isPlaying = true;

            try {
                do {
                    File chosenFile = mp3Files[random.nextInt(mp3Files.length)];
                    System.out.println("[AudioPlayer] Playing: " + chosenFile.getName());

                    try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(chosenFile))) {
                        player = new Player(bis);
                        player.play();
                    } catch (Exception e) {
                        System.err.println("[AudioPlayer] Error on " + chosenFile.getName() + ": " + e.getMessage());
                    }

                    Thread.sleep(200);

                } while (loop && isPlaying);

            } catch (InterruptedException ignored) {
                // Normal interruption (stop signal)
            } finally {
                isPlaying = false;
            }
        });

        playThread.setDaemon(true); // allows program to exit cleanly
        playThread.start();
    }

    /**
     * Stops the current playback and exits the loop if active.
     */
    public void stop(boolean removeFromList) {
        if (isPlaying) {
            isPlaying = false;
            loop = false;
            if (player != null) player.close();
            if (playThread != null) playThread.interrupt();
        }
        if (removeFromList) {
            players.remove(this);
        }
    }

    public void stop() {
        this.stop(true);
    }

    /**
     * Returns whether a sound is currently playing.
     *
     * @return {@code true} if playback is active, otherwise {@code false}
     */
    public boolean isPlaying() {
        return isPlaying;
    }
}
