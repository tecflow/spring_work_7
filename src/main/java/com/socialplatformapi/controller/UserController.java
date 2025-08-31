package com.socialplatformapi.controller;

import com.socialplatformapi.dto.auth.UserLoginRequest;
import com.socialplatformapi.dto.register.UserRegisterRequest;
import com.socialplatformapi.dto.response.ApiResponse;
import com.socialplatformapi.dto.response.AuthResponse;
import com.socialplatformapi.dto.user.UserSummary;
import com.socialplatformapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody @Valid UserRegisterRequest request) {
        String username = userService.register(request);
        return ResponseEntity.ok(new ApiResponse("User " + username + " registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid UserLoginRequest request) {
        AuthResponse authResponse = userService.login(request);
        return ResponseEntity.ok(authResponse);
    }

    @GetMapping
    public ResponseEntity<List<UserSummary>> getUsers(@RequestParam(defaultValue = "0") int page) {
        List<UserSummary> users = userService.getAllUserNames(PageRequest.of(page, 10, Sort.Direction.ASC, "firstName"));
        return ResponseEntity.ok(users);
    }
}
