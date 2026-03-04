package models;

// models.Coordinates.java (очищенный)
public class Coordinates {
    private long x;
    private int y;

    public Coordinates(long x, int y) {
        this.x = x;
        this.y = y;
    }

    public long getX() { return x; }
    public void setX(long x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
}