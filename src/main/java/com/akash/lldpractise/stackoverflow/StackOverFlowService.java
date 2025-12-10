package com.akash.lldpractise.stackoverflow;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StackOverFlowService {
    private static StackOverFlowService instance;
    private final PostManager postManager;
    private final SearchManager searchManager;
    private final Map<String, User> userMap;

    private StackOverFlowService(){
        this.postManager = new PostManager();
        this.searchManager = new SearchManager();
        this.userMap = new HashMap<>();
    }

    public static synchronized StackOverFlowService getInstance() {
        if (instance == null) {
            instance = new StackOverFlowService();
        }
        return instance;
    }

    public void registerUser(String name, String id){
        User user = new User(name, id);
        userMap.put(user.getId(), user);
    }

    public void addPost(String userId, String title) {
        User user = userMap.get(userId);
        String postId = postManager.addPost(userId, title);
        user.addScore(1);
    }

    public void addTagToPost(Tag tag, String postId) {
        postManager.addTagToPost(tag, postId);
    }

    public void removeTagFromPost(Tag tag, String postId) {
        postManager.removeTagFromPost(tag, postId);
    }

    public List<String> searchPosts(String query) {
        return searchManager.searchPosts(query);
    }

    public List<String> searchPostWithTag(String tag) {
        return searchManager.searchPostWithTag(tag);
    }

    public List<String> searchPostWithKeyword(String keyword) {
        return searchManager.searchPostWithKeyword(keyword);
    }

    public List<String> searchPostForUserId(String userId) {
        return searchManager.searchPostForUserId(userId);
    }

    public void addComment(String userId, String title, String postId) {
        postManager.addComment(userId, title, postId);
    }

    public void voteToPost(String userId, String postId) {
        postManager.voteToPost(userId, postId);
    }

    public void voteToComment(String userId, String commentId) {
        postManager.voteToComment(userId, commentId);
    }

}
