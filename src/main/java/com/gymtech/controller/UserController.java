package com.gymtech.controller;

import com.gymtech.dto.request.LoginRequest;
import com.gymtech.dto.response.JwtResponse; // <--- Import this
import com.gymtech.entity.User;
import com.gymtech.repository.UserRepository;
import com.gymtech.security.jwt.JwtUtils;     // <--- Import this
import com.gymtech.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtils jwtUtils; 

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        Optional<User> userOptional = userRepository.findByEmail(loginRequest.getEmail());
        
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                
                String token = jwtUtils.generateToken(user.getEmail());
                return ResponseEntity.ok(new JwtResponse(token, user.getUsername(), user.getRole()));
            }
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Email or Password");
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}