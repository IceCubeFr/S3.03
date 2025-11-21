package fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.GameMode;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Cellule;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay.LabyrintheObserver;

import java.util.Random;
import java.util.ArrayList;

public class RandomGen implements LabyGen {
    private Labyrinthe laby;

    @Override
    public Labyrinthe generate(double pourcentage, int height, int width, boolean canSeeAll, GameMode gm, int etape, int challenge, ArrayList<LabyrintheObserver> obs) {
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
        **/
        Labyrinthe laby = new Labyrinthe(height, width, canSeeAll, gm, etape, challenge, obs);
        laby.setLabyrinthe(new Cellule[height][width]);
        this.entreeSortie(laby);
        this.cheminAlea(laby, laby.getEntree());
        laby.setPourcentage((int)(pourcentage*100));
        int limite = Math.min((int)((pourcentage * (width*height) )), this.getNbCellFree(laby));
        System.out.println((int)((pourcentage * (width*height) )));
        int nbWalls = 0;
        UneFile<Cellule> chemin = laby.getChemin();
        Random alea = new Random();
        int x = 0;
        int y = 0;
        while(nbWalls < limite){
            if (!chemin.contains(laby.getLabyrinthe()[x][y])) {
                if (alea.nextInt(2) == 1 && this.isCellNotAWall(x, y, laby)) {
                    laby.getLabyrinthe()[x][y] = new Cellule(x, y, true);
                    nbWalls++;
                }
            }
            y++;
            if(y == width){
                y = 0;
                x++;
                if(x == height){
                    x = 0;
                }
            }
        }
        for(int h = 0; h < height; h++){
            for(int l = 0; l < width; l++){
                if(laby.getLabyrinthe()[h][l] == null){
                    laby.getLabyrinthe()[h][l] = new Cellule(h, l, false);
                }
            }
        }
        laby.notifyObserversLabyrinthe();
        laby.notifyObserversDeplacement();
        return laby;
    }

    public boolean isCellNotAWall(int x, int y, Labyrinthe l) {
        return l.getLabyrinthe()[x][y] == null || (l.getLabyrinthe()[x][y] != null && !l.getLabyrinthe()[x][y].isMur());
    }

    public int getNbCellFree(Labyrinthe l) {
        int free = 0;
        for(int i = 0; i < l.getHeight(); i++){
            for(int j = 0; j < l.getWidth(); j++){
                if(l.getLabyrinthe()[i][j] == null || (!l.getLabyrinthe()[i][j].isMur() && !l.getChemin().contains(l.getLabyrinthe()[i][j]))){
                    free++;
                }
            }
        }
        return free;
    }

    public void entreeSortie(Labyrinthe laby){
        Cellule[][] labyrintheCells = laby.getLabyrinthe();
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
            laby.setSortie(new Cellule(sort, laby.getWidth()-1, false));
            laby.getLabyrinthe()[sort][laby.getWidth()-1] = laby.getSortie();
        } else {
            sort = sortie.nextInt(laby.getWidth());
            laby.setSortie(new Cellule(laby.getHeight()-1, sort, false));
            labyrintheCells[laby.getHeight()-1][sort] = laby.getSortie();
        }
    }

    public void cheminAlea(Labyrinthe l, Cellule entree){
        UneFile<Cellule> chemin = new UneFile<Cellule>(l.getMaxChemin());
        l.setChemin(chemin);
        chemin.add(entree);
        Cellule c = entree;
        Random rand = new Random();
        int alea;
        try {
            Cellule[][] labyrintheCells = l.getLabyrinthe();
            while (((c.getX() != l.getSortie().getX()) || (c.getY() != l.getSortie().getY())) || chemin.getSize() < l.getMaxChemin()) {
                alea = rand.nextInt(4);
                if (alea == 0 && c.getX() < l.getHeight() - 1) {
                    c = new Cellule(c.getX() + 1, c.getY(), false);
                    labyrintheCells[c.getX()][c.getY()] = c;
                    chemin.add(c);
                } else if (alea == 1 && c.getY() < l.getWidth() - 1) {
                    c = new Cellule(c.getX(), c.getY() + 1, false);
                    labyrintheCells[c.getX()][c.getY()] = c;
                    chemin.add(c);
                } else if (alea == 2 && c.getX() > 0) {
                    c = new Cellule(c.getX() - 1, c.getY(), false);
                    labyrintheCells[c.getX()][c.getY()] = c;
                    chemin.add(c);
                } else if (alea == 3 && c.getY() > 0) {
                    c = new Cellule(c.getX(), c.getY() - 1, false);
                    labyrintheCells[c.getX()][c.getY()] = c;
                    chemin.add(c);
                }
                if(c.getX()==l.getSortie().getX() && c.getY()==l.getSortie().getY() && chemin.getSize()<l.getMinChemin()){
                    chemin.remove();
                    c = chemin.getElt(chemin.getSize()-1);
                }
            }
        } catch (Exception e) {
            System.out.println("File pleine");
        }
        if(l.getMaxChemin() == chemin.getSize()) {
            Cellule cell = chemin.getElt(l.getMaxChemin()-1);
            l.setSortie(cell);
        }
    }

}
