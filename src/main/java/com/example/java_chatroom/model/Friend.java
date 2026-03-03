package com.example.java_chatroom.model;

import lombok.Data;

@Data
public class Friend {
    private int friendId;
    private String friendName;

    public int getFriendId() {
        return friendId;
    }

    public void setFriendId(int friendId) {
        this.friendId = friendId;
    }

    public String getFriendName() {
        return friendName;
    }

    public void setFriendName(String friendName) {
        this.friendName = friendName;
    }
}
