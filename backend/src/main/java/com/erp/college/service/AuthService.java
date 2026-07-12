package com.erp.college.service;

import com.erp.college.dto.JwtResponse;
import com.erp.college.dto.LoginRequest;
import com.erp.college.dto.RegisterRequest;
import com.erp.college.entity.User;
import com.erp.college.exception.DuplicateResourceException;
import com.erp.college.repository.UserRepository;
import com.erp.college.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public JwtResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new DuplicateResourceException("Email already registered: " + req.email());
        }

        User user = User.builder()
            .fullName(req.fullName())
            .email(req.email())
            .password(passwordEncoder.encode(req.password()))
            .role(req.role())
            .build();

        userRepository.save(user);
        return buildJwtResponse(user);
    }

    public JwtResponse login(LoginRequest req) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.email(), req.password()));

        User user = userRepository.findByEmail(req.email())
            .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        return buildJwtResponse(user);
    }

    public JwtResponse refresh(String refreshToken) {
        if (!jwtUtil.isValid(refreshToken)) {
            throw new BadCredentialsException("Invalid or expired refresh token");
        }
        String email = jwtUtil.extractEmail(refreshToken);
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new BadCredentialsException("User not found"));

        return buildJwtResponse(user);
    }

    private JwtResponse buildJwtResponse(User user) {
        return new JwtResponse(
            jwtUtil.generateAccessToken(user.getEmail(), user.getRole()),
            jwtUtil.generateRefreshToken(user.getEmail(), user.getRole()),
            "Bearer",
            user.getId(),
            user.getEmail(),
            user.getRole()
        );
    }
}
