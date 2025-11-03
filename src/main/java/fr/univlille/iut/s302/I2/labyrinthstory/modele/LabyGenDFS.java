package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.*;

public class LabyGenDFS implements LabyGen {

    private final int width;
    private final int height;
    private final boolean canSeeAll;
    private final Utilisateur user;
    private final int etape;
    private final int challenge;

    public LabyGenDFS(int height, int width, boolean canSeeAll, Utilisateur user, int etape, int challenge) {
        this.height = height;
        this.width = width;
        this.canSeeAll = canSeeAll;
        this.user = user;
        this.etape = etape;
        this.challenge = challenge;
    }

    @Override
    public Labyrinthe generate(int pourcentage) {
        Labyrinthe laby = new Labyrinthe(height, width, canSeeAll, user, etape, challenge);
        Cellule[][] grid = new Cellule[height][width];

        // 1️⃣ Initialisation : toutes les cellules sont des murs
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = new Cellule(y, x, true);
            }
        }

        // 2️⃣ Point de départ
        Random rand = new Random();
        int startY = rand.nextInt(height);
        int startX = rand.nextInt(width);
        Stack<Cellule> stack = new Stack<>();
        grid[startY][startX].setMur(false);
        stack.push(grid[startY][startX]);

        // 3️⃣ Backtracking (DFS)
        int[][] directions = {{0,1},{1,0},{0,-1},{-1,0}};
        while (!stack.isEmpty()) {
            Cellule current = stack.peek();
            int cx = current.getY();
            int cy = current.getX();

            List<int[]> neighbors = new ArrayList<>();

            for (int[] dir : directions) {
                int nx = cx + dir[1] * 2;
                int ny = cy + dir[0] * 2;
                if (ny >= 0 && ny < height && nx >= 0 && nx < width && grid[ny][nx].isMur()) {
                    neighbors.add(new int[]{ny, nx});
                }
            }

            if (!neighbors.isEmpty()) {
                int[] next = neighbors.get(rand.nextInt(neighbors.size()));
                int ny = next[0];
                int nx = next[1];
                grid[(cy + ny) / 2][(cx + nx) / 2].setMur(false); // Ouvre le mur intermédiaire
                grid[ny][nx].setMur(false);
                stack.push(grid[ny][nx]);
            } else {
                stack.pop();
            }
        }

        // 4️⃣ Copie dans le Labyrinthe
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                laby.getCells()[y][x] = grid[y][x];
            }
        }

        // 5️⃣ Entrée et sortie
        laby.entreeSortie();

        // 6️⃣ Option : ajout de murs selon le pourcentage demandé
        int totalCells = height * width;
        int targetWalls = (pourcentage * totalCells) / 100;
        int currentWalls = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x].isMur()) currentWalls++;
            }
        }
        // Si besoin, on ajoute des murs aléatoires pour atteindre le pourcentage
        while (currentWalls < targetWalls) {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            if (!grid[y][x].isMur() && (grid[y][x] != laby.getEntree()) && (grid[y][x] != laby.getSortie())) {
                grid[y][x].setMur(true);
                currentWalls++;
            }
        }

        return laby;
    }
}
