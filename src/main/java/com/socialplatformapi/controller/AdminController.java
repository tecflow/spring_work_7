package com.socialplatformapi.controller;

import com.socialplatformapi.dto.register.UserRegisterRequest;
import com.socialplatformapi.model.User;
import com.socialplatformapi.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/register")
    @Operation(summary = "Register a new admin")
    public ResponseEntity<String> registerAdmin(@RequestBody UserRegisterRequest request) {
        String username = adminService.registerAdmin(request);
        return ResponseEntity.ok("Admin registered: " + username);
    }

    @Secured("ROLE_ADMIN")
    @DeleteMapping("/user/{userId}")
    @Operation(summary = "Delete a user")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId) {
        adminService.deleteUser(userId);
        return ResponseEntity.ok("User deleted with id: " + userId);
    }

    @Secured("ROLE_ADMIN")
    @DeleteMapping("/users")
    @Operation(summary = "Delete multiple users")
    public ResponseEntity<String> deleteUsers(@RequestBody List<Long> userIds) {
        adminService.deleteUsers(userIds);
        return ResponseEntity.ok("Users deleted: " + userIds);
    }

    @Secured("ROLE_ADMIN")
    @PostMapping("/promote/{userId}")
    @Operation(summary = "Promote a user to admin")
    public ResponseEntity<String> promoteToAdmin(@PathVariable Long userId) {
        User promoted = adminService.promoteToAdmin(userId);
        return ResponseEntity.ok("User promoted to admin: " + promoted.getUsername());
    }

    @Secured("ROLE_ADMIN")
    @DeleteMapping("/post/{postId}")
    @Operation(summary = "Delete a single post")
    public ResponseEntity<String> deletePost(@PathVariable Long postId) {
        adminService.deletePost(postId);
        return ResponseEntity.ok("Post deleted with id: " + postId);
    }

    @Secured("ROLE_ADMIN")
    @DeleteMapping("/posts/user/{userId}")
    @Operation(summary = "Delete all posts of a user")
    public ResponseEntity<String> deleteAllPostsByUser(@PathVariable Long userId) {
        adminService.deleteAllPostsByUser(userId);
        return ResponseEntity.ok("All posts deleted for user id: " + userId);
    }
}