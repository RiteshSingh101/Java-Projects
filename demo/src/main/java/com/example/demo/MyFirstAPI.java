package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyFirstAPI {
    @GetMapping("hey")
    public String Hey(){
        return "Hey This is Ritesh!";
    }

    @GetMapping("/hello/hey")
    public String Hello(){
        return "This is my first project";
    }
}
