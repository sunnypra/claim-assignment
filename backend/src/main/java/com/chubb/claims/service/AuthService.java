package com.chubb.claims.service;
import com.chubb.claims.domain.User;
import com.chubb.claims.dto.AuthRequest;
import com.chubb.claims.dto.AuthResponse;
import com.chubb.claims.repository.UserRepository;
import com.chubb.claims.security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
    public AuthService(AuthenticationManager authenticationManager, UserDetailsService userDetailsService, JwtUtils jwtUtils, UserRepository userRepository) {
        this.authenticationManager = authenticationManager; this.userDetailsService = userDetailsService;
        this.jwtUtils = jwtUtils; this.userRepository = userRepository;
    }
    public AuthResponse authenticate(AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        User u = userRepository.findByEmail(request.getEmail()).orElseThrow();
        String token = jwtUtils.generateToken(userDetails, u.getId(), u.getRole().name());
        return new AuthResponse(token);
    }
}