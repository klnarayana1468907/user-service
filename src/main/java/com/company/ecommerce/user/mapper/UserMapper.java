package com.company.ecommerce.user.mapper;

import com.company.ecommerce.user.dto.UserRequest;
import com.company.ecommerce.user.dto.UserResponse;
import com.company.ecommerce.user.entity.User;

public class UserMapper {

    // Convert Request DTO → Entity
    public static User toEntity(UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole("USER"); // default role
        return user;
    }

    // Convert Entity → Response DTO
    public static UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        return response;
    }
}
