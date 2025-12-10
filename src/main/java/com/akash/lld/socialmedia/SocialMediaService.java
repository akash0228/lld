package com.akash.lld.socialmedia;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SocialMediaService {
    private static SocialMediaService instance;
    private final Map<String, User> userMap;
    private final Map<String, Post> postsMap;

    public SocialMediaService() {
        this.userMap = new ConcurrentHashMap<>();
        this.postsMap = new ConcurrentHashMap<>();
    }

    public static synchronized SocialMediaService getInstance() {
        if (instance == null) {
            instance = new SocialMediaService();
        }
        return instance;
    }

    public User registerUser(String name, String email, String password, String bio) {
        User user = new User(name, email, password, bio);
        userMap.put(user.getId(), user);
        return user;
    }

    public User loginUser(String email, String password) {
        for (User user : userMap.values()) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }

    public void sendFriendRequest(String fromId, String toId) {
        User from = userMap.get(fromId);
        User to = userMap.get(toId);

        if (from == null || to == null) throw new IllegalArgumentException("User not found");

        if (from.isFriend(to)) return;

        FriendRequest req = new FriendRequest(from, to);
        to.receiveRequest(req);
        sendNotification(to, NotificationType.FRIEND_REQUEST, "Friend request from: " +from.getName());
    }

    public void acceptFriendRequest(String toId, String fromId) {
        User to = userMap.get(toId);
        User from = userMap.get(fromId);

        FriendRequest req = to.getRequestFrom(from);
        if(req == null) throw new IllegalArgumentException("No pending request");

        req.accept();
        to.addFriend(from);
        from.addFriend(to);
        sendNotification(from, NotificationType.FRIEND_REQUEST_ACCEPTED, "You are now friends with: "+to.getName());
    }

    public Post createPost(String userId, String content) {
        User user = userMap.get(userId);
        Post post = new Post(user, content);
        user.addPost(post);
        postsMap.put(post.getId(), post);
        return post;
    }

    public void likePost(String userId, String postId) {
        User user = userMap.get(userId);
        Post post = postsMap.get(postId);
        post.like(user);
        sendNotification(post.getAuthor(), NotificationType.LIKE, "Your post was liked by "+ user.getName());
    }

    public void commentOnPost(String userId, String postId, String text) {
        User user = userMap.get(userId);
        Post post = postsMap.get(postId);
        post.comment(user, text);
        sendNotification(post.getAuthor(), NotificationType.COMMENT, "Your post recieved a comment from "+user.getName());
    }

    public List<Post> getNewsFeed(String userId) {
        User user = userMap.get(userId);
        return user.getFriends().stream()
                .flatMap(friend -> friend.getPosts().stream())
                .sorted(Comparator.comparing(Post::getTimestamp).reversed())
                .limit(20)
                .toList();
    }


    private void sendNotification(User receiver, NotificationType type, String notificationText) {
        Notification notification = new Notification(receiver, type, notificationText);
        receiver.addNotification(notification);
    }

    public List<Notification> getNotification(String userId) {
        return userMap.get(userId).getNotifications();
    }
}
