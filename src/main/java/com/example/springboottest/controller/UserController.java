package com.example.springboottest.controller;
import com.example.springboottest.Repository.UserRepository;
import com.example.springboottest.User;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    // CREATE user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return repo.save(user);
    }

    // READ every user
    @GetMapping
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // READ one user

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); // Nú er 404 error í stað "null"
    }

    // UPDATE user info

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        if(!repo.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notandi fannst ekki");
        }
        repo.deleteById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User incoming){
        User existing = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notandi fannst ekki"));
        existing.setName(incoming.getName());
        return repo.save(existing);
    }


}
