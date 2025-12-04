package model;

import java.util.List;
import java.util.ArrayList;

public class Playlist {
    private String id;
    private String name;
    private List<Song> songs;

    public Playlist(String id, String name) {
        this.id = id;
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song s) {
        songs.add(s);
    }

    public void removeSong(Song s) {
        songs.remove(s);
    }

    public List<Song> getSongs() {
        return songs;
    }

    public String getName() {
        return name;
    }
    
    @Override
    public String toString() {
        return name;
    }
}