package com.fs.todoApp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;


@RestController()
public class TaskController {
    
    @GetMapping("/")
    public String home() {
        return "Hello, Trunk based development!";
    }
    
}
