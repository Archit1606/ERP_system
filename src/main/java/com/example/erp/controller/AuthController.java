package com.example.erp.controller;

import com.example.erp.dto.AuthRequest;
import com.example.erp.dto.AuthResponse;
import com.example.erp.dto.RegisterRequest;
import com.example.erp.model.User;
import com.example.erp.repository.UserRepository;
import com.example.erp.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    public AuthController(UserRepository userRepo,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil,
                          UserDetailsService userDetailsService) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepo.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setRole(req.getRole());
        u.setRefId(req.getRefId());
        userRepo.save(u);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        Optional<User> opt = userRepo.findByUsername(req.getUsername());
        if (opt.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");

        User user = opt.get();
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword()))
            return ResponseEntity.status(401).body("Invalid credentials");

        // Ab UserDetails load karna hai
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());

        // Token generate karna UserDetails + Role ke saath
        String token = jwtUtil.generateToken(userDetails, user.getRole());

        return ResponseEntity.ok(new AuthResponse(token, user.getRole()));
    }
}
