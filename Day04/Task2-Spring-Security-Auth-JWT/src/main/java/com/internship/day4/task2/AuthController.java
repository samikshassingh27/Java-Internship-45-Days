package com.internship.day4.task2;

import com.internship.day4.task2.security.JwtService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;
    public AuthController(JwtService jwtService) { this.jwtService = jwtService; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body) {
        String username = body.getOrDefault("username", "");
        String password = body.getOrDefault("password", "");
        // Demo-only identities. Replace with UserDetailsService + persistent users in real systems.
        String role;
        if (username.equals("admin") && password.equals("admin123")) role = "ADMIN";
        else if (username.equals("member") && password.equals("member123")) role = "USER";
        else return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Invalid credentials"));
        return ResponseEntity.ok(Map.of("token", jwtService.generate(username, role), "tokenType", "Bearer"));
    }
}
