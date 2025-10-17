package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.pojo.Address;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private Address address;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
        //return null;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
        /*return List.of("User1", "User2").stream().map(name -> {
            User user = new User();
            user.setFirstName(name);
            return user;
        }).toList();
    }*/
    }

    @GetMapping("/userhtml")
    public String getUserHtml() {
        String url = "http://www.google.com";
        String cont = restTemplate.getForObject(url, String.class);
        return cont;
    }

    @GetMapping("/address")
    public Address getAddress() {
        return address;
    }

}
