package com.akash.lldpractise.stackoverflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TagSearchStrategy implements SearchStrategy,PostObserver {
    final Map<String, List<String>> posts;

    public TagSearchStrategy() {
        this.posts = new HashMap<>();
    }

    @Override
    public void update(Post post) {
        for (Tag tag : post.getTags()) {
            posts.putIfAbsent(tag.name(), new ArrayList<>());
            posts.get(tag.name()).add(post.getId());
        }
    }

    @Override
    public List<String> searchPosts(String tag) {
        return posts.get(tag);
    }
}
