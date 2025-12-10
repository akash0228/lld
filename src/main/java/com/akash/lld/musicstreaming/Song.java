package com.akash.lld.musicstreaming;

import java.time.Duration;
import java.util.UUID;

public class Song {
    private final String id;
    private final String title;
    private final Duration duration;
    private final Artist artist;
    private final Album album;

    public Song(String title, Duration duration, Artist artist, Album album) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.duration = duration;
        this.artist = artist;
        this.album = album;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Duration getDuration() {
        return duration;
    }

    public Artist getArtist() {
        return artist;
    }

    public Album getAlbum() {
        return album;
    }
}
