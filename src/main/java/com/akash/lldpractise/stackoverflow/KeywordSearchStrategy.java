package com.akash.lldpractise.stackoverflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KeywordSearchStrategy implements SearchStrategy, PostObserver {

    final Map<String, String> posts;

    public KeywordSearchStrategy() {
        this.posts = new HashMap<>();
    }

    @Override
    public List<String> searchPosts(String query) {
        List<String> postList = new ArrayList<>();
        for (String post : posts.keySet()){
            if (post.contains(query)){
                postList.add(posts.get(post));
            }
        }

        return postList;
    }

    @Override
    public void update(Post post) {
        posts.put(post.getTitle(), post.getId());
    }
}
