package com.akash.lld.musicstreaming;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MusicLibrary {
    private static MusicLibrary instance;
    private final Map<String, Song> songs;
    private final Map<String, Album> albums;
    private final Map<String, Artist> artists;

    private MusicLibrary(){
        this.songs = new ConcurrentHashMap<>();
        this.albums = new ConcurrentHashMap<>();
        this.artists = new ConcurrentHashMap<>();
    }

    public static MusicLibrary getInstance() {
        if (instance == null) {
            instance = new MusicLibrary();
        }
        return instance;
    }

    public void addSong(Song song) {
        songs.put(song.getId(), song);
    }

    public void addAlbum(Album album) {
        albums.put(album.getId(), album);
        for(Song song : album.getSongs()) {
            songs.put(song.getId(), song);
        }
    }

    public void addArtist(Artist artist) {
        artists.put(artist.getId(), artist);
        for (Album album : artist.getAlbums()) {
            albums.put(album.getId(), album);
        }
    }

    public Song getSong(String songId) {
        return songs.get(songId);
    }

    public List<Song> getSongs() {
        return songs.values().stream().toList();
    }

    public Album getAlbum(String albumId) {
        return albums.get(albumId);
    }

    public Artist getArtist(String artistId) {
        return artists.get(artistId);
    }
}
