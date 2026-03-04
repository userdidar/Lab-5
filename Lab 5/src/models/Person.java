package models;// models.Person.java (очищенный от валидации)
import java.time.ZonedDateTime;

public class Person implements Comparable<Person> {
    private int id;
    private String name;
    private Coordinates coordinates;
    private ZonedDateTime creationDate;
    private int height;
    private Color eyeColor;
    private Color hairColor;
    private Country nationality;
    private Location location;

    public Person(String name, Coordinates coordinates, int height,
                  Color eyeColor, Color hairColor, Country nationality, Location location) {
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = ZonedDateTime.now();
        this.height = height;
        this.eyeColor = eyeColor;
        this.hairColor = hairColor;
        this.nationality = nationality;
        this.location = location;
    }

    public Person(int id, String name, Coordinates coordinates, ZonedDateTime creationDate,
                  int height, Color eyeColor, Color hairColor, Country nationality, Location location) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.height = height;
        this.eyeColor = eyeColor;
        this.hairColor = hairColor;
        this.nationality = nationality;
        this.location = location;
    }

    // Геттеры и сеттеры (без валидации)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    public Country getNationality() { return nationality; }
    public void setNationality(Country nationality) { this.nationality = nationality; }

    public Coordinates getCoordinates() { return coordinates; }
    public void setCoordinates(Coordinates coordinates) { this.coordinates = coordinates; }

    public ZonedDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(ZonedDateTime creationDate) { this.creationDate = creationDate; }

    public Color getEyeColor() { return eyeColor; }
    public void setEyeColor(Color eyeColor) { this.eyeColor = eyeColor; }

    public Color getHairColor() { return hairColor; }
    public void setHairColor(Color hairColor) { this.hairColor = hairColor; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

    @Override
    public int compareTo(Person other) {
        int heightCompare = Integer.compare(this.height, other.height);
        if (heightCompare != 0) {
            return heightCompare;
        }
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("models.Person[id=%d, name='%s', coords=(%d,%d), height=%d, eye=%s, hair=%s, country=%s, location=(%.1f,%.1f,%d)]",
                id, name, coordinates.getX(), coordinates.getY(), height,
                eyeColor != null ? eyeColor : "null",
                hairColor != null ? hairColor : "null",
                nationality,
                location != null ? location.getX() : 0,
                location != null ? location.getY() : 0,
                location != null ? location.getZ() : 0);
    }
}