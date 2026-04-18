package model;

public abstract class Entitas {
    protected int x, y;

    public int getX() { return x; }
    public int getY() { return y; }

    public void setPosisi(int x, int y) {
        this.x = x;
        this.y = y;
    }
}