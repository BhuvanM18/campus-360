package com.campus360.controller;

import com.campus360.model.Role;
import com.campus360.model.User;
import com.campus360.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        if (userRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already registered"));
        }
        User user = new User();
        user.setFullName(body.getOrDefault("fullName", "Campus User"));
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(body.get("password")));
        user.setRole(Role.valueOf(body.getOrDefault("role", "STUDENT").toUpperCase()));
        user.setDepartment(body.getOrDefault("department", "CSE"));
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Registered successfully", "role", user.getRole()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        return userRepository.findByEmail(body.get("email"))
                .filter(u -> passwordEncoder.matches(body.get("password"), u.getPasswordHash()))
                .map(u -> ResponseEntity.ok(Map.of(
                        "token", UUID.randomUUID().toString(),
                        "userId", u.getId(),
                        "fullName", u.getFullName(),
                        "role", u.getRole(),
                        "department", u.getDepartment()
                )))
                .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
    }
}
