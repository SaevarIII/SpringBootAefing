package com.example.springboottest.controller;
import com.example.springboottest.User;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/users")
public class UserController {
    private final Map<Long, User> users = new ConcurrentHashMap<>(); // Búa til hashmap (dataset) fyrir notendur
    private long nextId = 1; //id fyrir hvern og einn notenda

    //CREATE user
    @PostMapping
    public User createUser(@RequestBody User user){
        user.setid(nextId++);
        users.put(user.getId(), user);
        return user;
    }

    //READ all users
    @GetMapping
    public Collection<User> getUsers(){
        return users.values();
    }
}
