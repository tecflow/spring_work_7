package com.socialplatformapi.service;

import com.socialplatformapi.dto.auth.UserLoginRequest;
import com.socialplatformapi.dto.register.UserRegisterRequest;
import com.socialplatformapi.dto.response.AuthResponse;
import com.socialplatformapi.dto.user.UserSummary;
import com.socialplatformapi.exception.auth.InvalidCredentialsException;
import com.socialplatformapi.mappers.UserMapper;
import com.socialplatformapi.model.User;
import com.socialplatformapi.repository.UserRepository;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.*;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String register(UserRegisterRequest request) {
        User user = UserMapper.mapToEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("ROLE_USER");
        return userRepository.save(user).getUsername();
    }

    public AuthResponse login(UserLoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        String token = jwtService.generateToken(user.getUsername(), user.getEmail(), user.getRole());
        long expiresAt = jwtService.getExpirationTimestamp();

        return new AuthResponse(token, expiresAt);
    }

    public Authentication authenticate(String token) { //სტრინგ ტოკენს ვაქცევთ Authentication-ის ობიექტად OncePerRequestFilter-ში
        return jwtService.parseToken(token);
    }

    public List<UserSummary> getAllUserNames(Pageable pageable) {
        return userRepository.findAllProjectedBy(pageable);
    }
}
