package com.internship.day4.task2;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class ProtectedController {
    @GetMapping("/api/public/health") public Map<String,String> health() {
        return Map.of("status", "UP");
    }
    @GetMapping("/api/profile") public Map<String,String> profile(java.security.Principal principal) {
        return Map.of("message", "Authenticated", "username", principal.getName());
    }
    @GetMapping("/api/admin/dashboard") public Map<String,String> admin() {
        return Map.of("message", "Admin access granted");
    }
}
