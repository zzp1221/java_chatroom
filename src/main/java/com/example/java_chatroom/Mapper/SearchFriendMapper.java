package com.example.java_chatroom.Mapper;

import com.example.java_chatroom.model.Friend;
import com.example.java_chatroom.model.SearchFriend;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SearchFriendMapper {
    SearchFriend searchFriendById(Integer userId);
}
