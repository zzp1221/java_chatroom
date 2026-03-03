package com.example.java_chatroom.controller;

import com.example.java_chatroom.Mapper.SearchFriendMapper;
import com.example.java_chatroom.model.Friend;
import com.example.java_chatroom.model.SearchFriend;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SearchFriendController {
    @Autowired
    SearchFriendMapper searchFriendMapper;
    @PostMapping ("/SearchFriend")
    public Object searchFriend(Integer friendId,HttpServletRequest request) {
        SearchFriend friend = searchFriendMapper.searchFriendById(friendId);
        if (friend == null) {
            return new Friend();
        }
        return friend;
    }
}
