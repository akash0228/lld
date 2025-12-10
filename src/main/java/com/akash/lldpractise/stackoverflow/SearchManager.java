package com.akash.lldpractise.stackoverflow;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SearchManager {
    private final List<SearchStrategy> searchStrategies;

    public SearchManager() {
        this.searchStrategies = new ArrayList<>();
    }

    public void addSearchStrategy(SearchStrategy searchStrategy) {
        searchStrategies.add(searchStrategy);
    }

    public List<String> searchPosts(String query) {
        Set<String> posts = new HashSet<>();
        for (SearchStrategy searchStrategy : searchStrategies) {
            posts.addAll(searchStrategy.searchPosts(query));
        }
        return posts.stream().toList();
    }

    public List<String> searchPostWithTag(String tag) {
        List<String> posts = new ArrayList<>();
        for (SearchStrategy searchStrategy : searchStrategies) {
            if (searchStrategy instanceof TagSearchStrategy) {
                posts.addAll(searchStrategy.searchPosts(tag));
            }
        }
        return posts;
    }

    public List<String> searchPostWithKeyword(String keyword) {
        List<String> posts = new ArrayList<>();
        for (SearchStrategy searchStrategy : searchStrategies) {
            if (searchStrategy instanceof KeywordSearchStrategy) {
                posts.addAll(searchStrategy.searchPosts(keyword));
            }
        }
        return posts;
    }

    public List<String> searchPostForUserId(String userId) {
        List<String> posts = new ArrayList<>();
        for (SearchStrategy searchStrategy : searchStrategies) {
            if (searchStrategy instanceof UserIdSearchStrategy) {
                posts.addAll(searchStrategy.searchPosts(userId));
            }
        }
        return posts;
    }
}
