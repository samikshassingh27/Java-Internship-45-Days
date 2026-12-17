package com.internship.day3.task2.controller;

import com.internship.day3.task2.exception.InvalidRequestException;
import com.internship.day3.task2.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
@Validated
public class ErrorDemoController {

    @GetMapping("/success")
    public String success() {
        return "Application is working successfully!";
    }

    @GetMapping("/not-found")
    public String notFound() {
        throw new ResourceNotFoundException("Requested resource was not found");
    }

    @GetMapping("/invalid")
    public String invalid() {
        throw new InvalidRequestException("The request contains invalid data");
    }

    @GetMapping("/validate/{id}")
    public String validateId(@PathVariable @Min(value = 1, message = "ID must be at least 1") int id) {
        return "Valid ID: " + id;
    }

    @PostMapping("/validate")
    public String validateBody(@Valid @RequestBody DemoRequest request) {
        return "Hello, " + request.getName() + "!";
    }

    @GetMapping("/server-error")
    public String serverError() {
        throw new RuntimeException("Simulated internal error");
    }

    public static class DemoRequest {

        @NotBlank(message = "Name cannot be blank")
        private String name;

        public String getName() { return name; }

        public void setName(String name) { this.name = name; }
    }
}
