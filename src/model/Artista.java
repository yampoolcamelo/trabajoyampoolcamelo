package model;

public class Artista {
    
    private String id;
    private String name;
    private String country;

    public Artista(String id, String name) {
        this.id = id;
        this.name = name;
        this.country = ""; 
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String c) {
        this.country = c;
    }

    @Override
    public String toString() {
        return name; 
    }
}