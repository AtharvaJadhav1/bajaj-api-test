package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "API is working 🚀";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Atharva!";
    }
}