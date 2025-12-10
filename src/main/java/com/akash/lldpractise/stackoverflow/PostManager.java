package com.akash.lldpractise.stackoverflow;

import java.util.*;

public class PostManager implements PostSubject {

    private final List<PostObserver> postObservers;
    private final Map<String, Post> postMap;
    private final Map<String, Comment> commentMap;

    public PostManager() {
        this.postObservers = new ArrayList<>();
        this.postMap = new HashMap<>();
        this.commentMap = new HashMap<>();
    }

    @Override
    public void addObserver(PostObserver observer) {
        postObservers.add(observer);
    }

    @Override
    public void removeObserver(PostObserver observer) {
        postObservers.remove(observer);
    }

    @Override
    public void notifyAll(Post post) {
        for (PostObserver observer : postObservers) {
            observer.update(post);
        }
    }

    public String addPost(String userId, String title) {
        Post post = new Post(UUID.randomUUID().toString(), userId, title);
        postMap.put(post.getId(), post);
        notifyAll(post);
        return post.getId();
    }

    public void addTagToPost(Tag tag, String postId) {
        Post post = postMap.get(postId);
        post.addTag(tag);
        notifyAll(post);
    }

    public void removeTagFromPost(Tag tag, String postId) {
        Post post = postMap.get(postId);
        post.removeTag(tag);
        notifyAll(post);
    }

    public void addComment(String userId, String title, String postId) {
        Comment comment = new Comment(UUID.randomUUID().toString(), userId, title);
        Post post = postMap.get(postId);
        post.addComment(comment);
        commentMap.put(comment.getId(), comment);
    }

    public void voteToPost(String userId, String postId) {
        Post post = postMap.get(postId);
        post.addVote(userId);
    }

    public void voteToComment(String userId, String commentId) {
        Comment comment = commentMap.get(commentId);
        comment.addVote(userId);
    }
}
