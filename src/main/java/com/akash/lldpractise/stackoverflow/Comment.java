package com.akash.lldpractise.stackoverflow;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Comment {
    private final String id;
    private final String userId;
    private final String title;
    private final Set<String> votes;
    private final List<Comment> comments;


    public Comment(String id, String userId, String title) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.votes = new HashSet<>();
        this.comments = new ArrayList<>();
    }

    public void addVote(String userId) {
        votes.add(userId);
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public List<String> getVotes() {
        return votes.stream().toList();
    }

    public List<Comment> getComments() {
        return comments;
    }

    public int voteCount() {
        return votes.size();
    }
}
