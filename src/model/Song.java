package model;

public class Song {
    private String id;
    private String title;
    private int durationSeconds;
    private Artista artist;

    public Song(String id, String title, Artista artist) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.durationSeconds = 0;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Artista getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDuration(int seconds) {
        this.durationSeconds = seconds;
    }

    @Override
    public String toString() {
        return title + " (" + artist.getName() + ")";
    }
}