package peta;

import java.util.Random;

public class PetaGame {
    private TipeTile[][] grid;
    private int width = 15;
    private int height = 10;

    public void generate(int level) {
        grid = new TipeTile[height][width];
        Random r = new Random();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                int n = r.nextInt(100);

                if (n < 50 - level) grid[y][x] = TipeTile.KOSONG;
                else if (n < 70) grid[y][x] = TipeTile.BATU;
                else if (n < 85) grid[y][x] = TipeTile.TEMBOK;
                else if (n < 95) grid[y][x] = TipeTile.DIAMOND;
                else grid[y][x] = TipeTile.NYAWA;
            }
        }
    }

    public TipeTile get(int x, int y) { return grid[y][x]; }
    public void set(int x, int y, TipeTile t) { grid[y][x] = t; }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public boolean masihAdaDiamond() {
        for (var row : grid)
            for (var t : row)
                if (t == TipeTile.DIAMOND) return true;
        return false;
    }

    public int count(TipeTile tile) {
        int count = 0;
        for (var row : grid)
            for (var t : row)
                if (t == tile) count++;
        return count;
    }
}