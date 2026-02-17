package com.example.springboottest.controller;

import com.example.springboottest.HelloRequest;
import com.example.springboottest.Message;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class HelloController{

    @GetMapping("/hello")
    public Message hello(){
        return new Message("Sælir!");
    }
    @PostMapping("/hello")
    public Message helloPost(@RequestBody HelloRequest request){
        return new Message("Hello" + request.getName());
    }





}