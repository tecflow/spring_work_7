package com.socialplatformapi.service;

import com.socialplatformapi.config.CustomAuthentication;
import com.socialplatformapi.exception.auth.AuthenticationException;
import com.socialplatformapi.exception.auth.InvalidCredentialsException;
import com.socialplatformapi.model.User;
import com.socialplatformapi.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthorizationService {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public User getLoggedInUser(HttpServletRequest request) { // ვიღებთ JWT-ს Authentication-ის ობიექტიდან, ვაქცევთ მას CustomAuthentication-ის ობიექტად და ამ იფორმაციით ვიღებთ იუზერს ბაზიდან
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new InvalidCredentialsException("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7); // Remove "Bearer "
        Authentication auth = jwtService.parseToken(token);
        CustomAuthentication customAuth = (CustomAuthentication) auth;

        return userRepository.findByUsername(customAuth.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("User not found"));
    }
}