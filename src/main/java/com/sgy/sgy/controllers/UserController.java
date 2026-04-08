package com.sgy.sgy.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {

    @GetMapping("/create-user")
    public Map<String,Object> createUser(){
        Map<String,Object> createdUser = new HashMap<>();

        createdUser.put("status","ok");

        return createdUser;
    }

    @GetMapping("edit-user/{id}")
    public String editUser(@PathVariable("id") String id){
        return "edit with id: "+id;
    }


    public static void main(String[] args) {
        UserController uc = new UserController();
        String rs = uc.editUser("test");
        System.out.println(rs);
    }

}
