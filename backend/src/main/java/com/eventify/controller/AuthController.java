package com.eventify.controller;

import com.eventify.dto.LoginRequest;
import com.eventify.dto.LoginResponse;
import com.eventify.model.User;
import com.eventify.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
        
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            if (user.getPassword().equals(request.getPassword())) {
                // Return success
                return ResponseEntity.ok(new LoginResponse(true, "Login successful", user.getId(), user.getName()));
            } else {
                return ResponseEntity.status(401).body(new LoginResponse(false, "Invalid password", null, null));
            }
        } else {
            // Auto-register the user if they don't exist
            User newUser = new User();
            newUser.setEmail(request.getEmail());
            newUser.setPassword(request.getPassword());
            newUser.setName(request.getEmail().split("@")[0]); // Use part of email as name
            newUser.setRole("Organizer");
            userRepository.save(newUser);
            return ResponseEntity.ok(new LoginResponse(true, "Registration & Login successful", newUser.getId(), newUser.getName()));
        }
    }
}
