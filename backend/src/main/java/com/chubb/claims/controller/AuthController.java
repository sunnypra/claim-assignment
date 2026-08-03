package com.chubb.claims.controller;
import com.chubb.claims.dto.AuthRequest;
import com.chubb.claims.dto.AuthResponse;
import com.chubb.claims.dto.RegisterRequest;
import com.chubb.claims.dto.UserResponse;
import com.chubb.claims.service.AuthService;
import com.chubb.claims.repository.UserRepository;
import com.chubb.claims.domain.User;
import com.chubb.claims.domain.Role;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthController(AuthService authService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.authenticate(request));
    }
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole(Role.valueOf(request.getRole()));
        user.setMarket(request.getMarket());
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }
    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(Principal principal) {
        User u = userRepository.findByEmail(principal.getName()).orElseThrow();
        return ResponseEntity.ok(new UserResponse(u.getId(), u.getEmail(), u.getFirstName(), u.getLastName(), u.getRole().name(), u.getMarket()));
    }
}