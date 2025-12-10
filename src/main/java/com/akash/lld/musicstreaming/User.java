package com.akash.lld.musicstreaming;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class User {
    private final String id;
    private final String name;
    private final String password;
    private final Map<String, Playlist> playlists;
    private final PlaybackSession playback;

    public User(String name, String password) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.password = password;
        this.playlists = new HashMap<>();
        this.playback = new PlaybackSession();
    }

    public void createPlaylist(String name) {
        Playlist playlist = new Playlist(name, this);
        playlists.put(playlist.getId(), playlist);
    }

    public void removePlaylist(String playlistId) {
        playlists.remove(playlistId);
    }

    public void play(Song song) {
        playback.play(song);
    }

    public void pause() {
        playback.pause();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public List<Playlist> getPlaylists() {
        return playlists.values().stream().toList();
    }

    public Playlist getPlaylist(String playlistId) {
        return playlists.get(playlistId);
    }
}
