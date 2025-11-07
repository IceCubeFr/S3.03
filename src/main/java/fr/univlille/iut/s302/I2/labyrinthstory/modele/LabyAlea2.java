package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class LabyAlea2 implements LabyGen {
    private Labyrinthe laby;

    @Override
    public Labyrinthe generate(int pourcentage, Labyrinthe laby) {
        /**
        Cellule[][] grid = new Cellule[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = new Cellule(y, x, true);
            }
        }

        Random rand = new Random();
        int startY = rand.nextInt(height);
        int startX = rand.nextInt(width);
        Stack<Cellule> stack = new Stack<>();
        grid[startY][startX].setMur(false);
        stack.push(grid[startY][startX]);

        int[][] directions = {{0,1},{1,0},{0,-1},{-1,0}};

        while (!stack.isEmpty()) {
            Cellule current = stack.peek();
            int cy = current.getX();
            int cx = current.getY();

            List<int[]> neighbors = new ArrayList<>();

            for (int[] dir : directions) {
                int ny = cy + dir[0] * 2;
                int nx = cx + dir[1] * 2;
                if (ny >= 0 && ny < height && nx >= 0 && nx < width && grid[ny][nx].isMur()) {
                    neighbors.add(new int[]{ny, nx});
                }
            }

            if (!neighbors.isEmpty()) {
                int[] next = neighbors.get(rand.nextInt(neighbors.size()));
                int ny = next[0];
                int nx = next[1];
                grid[(cy + ny) / 2][(cx + nx) / 2].setMur(false);
                grid[ny][nx].setMur(false);
                stack.push(grid[ny][nx]);
            } else {
                stack.pop();
            }
        }

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                laby.getCells()[y][x] = grid[y][x];
            }
        }

        laby.entreeSortie();

        int totalCells = height * width;
        int targetWalls = (pourcentage * totalCells) / 100;
        int currentWalls = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x].isMur()) currentWalls++;
            }
        }

        while (currentWalls < targetWalls) {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            if (!grid[y][x].isMur() && !grid[y][x].equals(laby.getEntree()) && !grid[y][x].equals(laby.getSortie())) {
                grid[y][x].setMur(true);
                currentWalls++;
            }
        }

        laby.genererLabyrinthe(pourcentage);
        return laby;

        laby.setLabyrinthe(new Cellule[this.height][width]);
        this.entreeSortie();
        this.cheminAlea();
        this.pourcentage = pourcentage;
        int limite = Math.min((pourcentage * (this.width*this.height) )/100, this.getNbCellFree());
        int nbWalls = 0;
        Random alea = new Random();
        int x = 0;
        int y = 0;
        while(nbWalls < limite){
            if (!this.chemin.contains(this.labyrinthe[x][y])) {
                if (alea.nextInt(2) == 1 && this.isCellNotAWall(x, y)) {
                    this.labyrinthe[x][y] = new Cellule(x, y, true);
                    nbWalls++;
                }
            }
            y++;
            if(y == this.getWidth()){
                y = 0;
                x++;
                if(x == this.getHeight()){
                    x = 0;
                }
            }
        }
        for(int h = 0; h < this.getHeight(); h++){
            for(int l = 0; l < this.getWidth(); l++){
                if(this.labyrinthe[h][l] == null){
                    this.labyrinthe[h][l] = new Cellule(h, l, false);
                }
            }
        }
        notifyObserversLabyrinthe();
        notifyObserversDeplacement();
        return laby;
    }
    public void entreeSortie(Labyrinthe laby){
        laby.setEntree(new Cellule(2, 0, false));
        laby.setPosX(2);
        laby.setPosY(0);
        laby.getLabyrinthe()[2][0] = laby.getEntree();
        Random mur = new Random();
        Random sortie = new Random();
        int sort;
        int alea = mur.nextInt(2);
        if(alea == 0){
            sort = sortie.nextInt(laby.getHeight());
            laby.setSortie(new Cellule(sort, this.width-1, false));
            laby.getLabyrinthe()[sort][laby.getWidth()-1] = laby.getSortie();
        } else {
            sort = sortie.nextInt(this.width);
            this.sortie = new Cellule(this.height-1, sort, false);
            this.labyrinthe[this.height-1][sort] = this.sortie;
        }
        **/
        return laby;
    }

}
