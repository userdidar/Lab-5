package models;

// models.Location.java (очищенный)
public class Location {
    private float x;
    private Double y;
    private Long z;

    public Location(float x, Double y, Long z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public float getX() { return x; }
    public void setX(float x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }

    public Long getZ() { return z; }
    public void setZ(Long z) { this.z = z; }
}