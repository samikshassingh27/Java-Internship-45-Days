package com.internship.day2.task2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return "Welcome to Java Development - Day 2 Task 2!";
    }
    @GetMapping("/api/hello")
    public String hello() {
        return "Hello! Your Spring Boot REST API is working successfully.";
    }
}