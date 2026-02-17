package com.example.springboottest.controller;
import com.example.springboottest.Repository.UserRepository;
import com.example.springboottest.User;
import org.apache.tomcat.Jar;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import com.example.springboottest.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository repo = null;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return repo.save(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @GetMapping("/id")
    getUserById(@PathVariable Long id) {
        return repo.FindById(id).orElse(null);

    }

    private final Map<Long, User> users = new ConcurrentHashMap<>(); // Búa til hashmap (dataset) fyrir notendur
    private long nextId = 1; //id fyrir hvern og einn notenda

}
