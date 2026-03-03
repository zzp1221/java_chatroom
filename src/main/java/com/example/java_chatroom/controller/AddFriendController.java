package com.example.java_chatroom.controller;

import com.example.java_chatroom.Mapper.AddFriendMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddFriendController {
    @Autowired
    AddFriendMapper addFriendMapper;

    @RequestMapping("/addFriend")
    public void addFriend(Integer userId, Integer friendId) {
        addFriendMapper.addFriend(userId, friendId);
        addFriendMapper.reserve( friendId,userId);
    }

}
