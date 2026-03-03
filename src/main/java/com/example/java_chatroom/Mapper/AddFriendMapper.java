package com.example.java_chatroom.Mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AddFriendMapper {
     void addFriend(Integer userId, Integer friendId);
     void reserve(Integer userId, Integer friendId);
}
