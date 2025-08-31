package com.socialplatformapi.service;

import com.socialplatformapi.dto.register.UserRegisterRequest;
import com.socialplatformapi.exception.auth.UserNotFoundException;
import com.socialplatformapi.mappers.UserMapper;
import com.socialplatformapi.model.User;
import com.socialplatformapi.repository.PostRepository;
import com.socialplatformapi.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AdminService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PostRepository postRepository; // inject PostRepository

    public String registerAdmin(UserRegisterRequest request) {
        User admin = UserMapper.mapToEntity(request);
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole("ROLE_ADMIN");
        return userRepository.save(admin).getUsername();
    }

    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id " + userId + " not found"));

        userRepository.delete(user); // cascade deletes posts if set in User entity
    }

    public void deleteUsers(List<Long> userIds) {
        userIds.forEach(this::deleteUser);
    }

    public User promoteToAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id " + userId + " not found"));

        user.setRole("ROLE_ADMIN");
        return userRepository.save(user);
    }

    // Delete a single post by its ID
    public void deletePost(Long postId) {
        postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post with id " + postId + " not found"));
        postRepository.deleteById(postId);
    }

    // Delete all posts of a user by user ID
    public void deleteAllPostsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id " + userId + " not found"));
        postRepository.deleteAll(user.getPosts());
    }
}

