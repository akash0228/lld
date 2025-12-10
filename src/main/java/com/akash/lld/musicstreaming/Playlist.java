package com.akash.lld.musicstreaming;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Playlist {
    private final String id;
    private final String name;
    private final User owner;
    private final List<Song> songs;


    public Playlist(String name, User owner) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.owner = owner;
        this.songs = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public User getOwner() {
        return owner;
    }

    public List<Song> getSongs() {
        return List.copyOf(songs);
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }
}
