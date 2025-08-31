package com.socialplatformapi.mappers;

import com.socialplatformapi.dto.register.UserRegisterRequest;
import com.socialplatformapi.model.User;

public class UserMapper {
    public static User mapToEntity(UserRegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setBirthDate(request.getBirthDate()); // <<< ADD THIS
        return user;
    }
}
