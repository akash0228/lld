package com.akash.lld.musicstreaming;

import java.util.List;
import java.util.UUID;

public class Artist {
    private final String id;
    private final String name;
    private final List<Album> albums;


    public Artist(String name, List<Album> albums) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.albums = albums;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    public void addAlbum(Album album) {
        albums.add(album);
    }
}
