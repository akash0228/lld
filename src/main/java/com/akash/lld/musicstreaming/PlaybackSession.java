package com.akash.lld.musicstreaming;

public class PlaybackSession {

    private Song currentSong;
    private boolean isPlaying;
    private int currentTime;

    public synchronized void play(Song song) {
        this.currentSong = song;
        this.isPlaying = true;
        currentTime = 0;
        System.out.println("Now Playing: "+currentSong.getTitle());
    }

    public synchronized void pause() {
        if (currentSong !=null && isPlaying){
            isPlaying = false;
            System.out.println("Paused: "+currentSong.getTitle());
        }
    }

    public void seekTo(int time) {
        currentTime = time;
        System.out.println("Seeked "+currentSong.getTitle()+" to "+currentTime);
    }

    public synchronized Song getCurrentSong() {
        return currentSong;
    }

    public synchronized boolean isPlaying() {
        return isPlaying;
    }
}
