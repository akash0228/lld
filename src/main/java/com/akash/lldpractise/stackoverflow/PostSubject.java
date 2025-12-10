package com.akash.lldpractise.stackoverflow;

public interface PostSubject {
    void addObserver(PostObserver observer);
    void removeObserver(PostObserver observer);
    void notifyAll(Post post);
}
