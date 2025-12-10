package com.akash.lld.socialmedia;

public class FriendRequest {
    private final User from;
    private final User to;
    private FriendRequestStatus status = FriendRequestStatus.PENDING;


    public FriendRequest(User from, User user) {
        this.from = from;
        to = user;
    }

    public void accept() {
        this.status = FriendRequestStatus.ACCEPTED;
    }

    public void reject() {
        this.status = FriendRequestStatus.REJECTED;
    }

    public User getFrom() {
        return from;
    }

    public User getTo() {
        return to;
    }

    public FriendRequestStatus getStatus() {
        return status;
    }
}
