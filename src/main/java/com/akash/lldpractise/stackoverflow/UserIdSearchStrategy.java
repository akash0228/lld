package com.akash.lldpractise.stackoverflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserIdSearchStrategy implements SearchStrategy,PostObserver {
    final Map<String, List<String>> posts;

    public UserIdSearchStrategy() {
        this.posts = new HashMap<>();
    }

    @Override
    public void update(Post post) {
        posts.putIfAbsent(post.getUserId(), new ArrayList<>());
        posts.get(post.getUserId()).add(post.getId());
    }

    @Override
    public List<String> searchPosts(String query) {
        return posts.get(query);
    }
}
