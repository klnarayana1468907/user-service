package com.company.ecommerce.user.service;

import java.util.Optional;

import com.company.ecommerce.user.dto.UserRequest;
import com.company.ecommerce.user.dto.UserResponse;
import com.company.ecommerce.user.entity.User;

public interface UserService {

    UserResponse registerUser(UserRequest request);

    UserResponse getUserById(Long id);
    
    Optional<User> getUserByEmail(String email);


}
