package com.akash.lldpractise.stackoverflow;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Post {
    private final String id;
    private final String userId;
    private final String title;
    private final Set<String> votes;
    private final List<Comment> comments;
    private final Set<Tag> tags;

    public Post(String id, String userId, String title) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.votes = new HashSet<>();
        this.comments = new ArrayList<>();
        this.tags = new HashSet<>();
    }

    public void addVote(String userId) {
        votes.add(userId);
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public void addTag(Tag tag) {
        tags.add(tag);
    }

    public void removeTag(Tag tag) {
        tags.remove(tag);
    }

    public String getUserId() {
        return userId;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public List<String> getVotes() {
        return votes.stream().toList();
    }

    public String getId() {
        return id;
    }

    public List<Tag> getTags() {
        return tags.stream().toList();
    }

    public String getTitle() {
        return title;
    }

    public int getVoteCount() {
        return votes.size();
    }
}
