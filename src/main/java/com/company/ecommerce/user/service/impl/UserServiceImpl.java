package com.company.ecommerce.user.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.company.ecommerce.user.dto.UserRequest;
import com.company.ecommerce.user.dto.UserResponse;
import com.company.ecommerce.user.entity.User;
import com.company.ecommerce.user.exception.UserNotFoundException;
import com.company.ecommerce.user.mapper.UserMapper;
import com.company.ecommerce.user.repository.UserRepository;
import com.company.ecommerce.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection (best practice)
    public UserServiceImpl(UserRepository userRepository,PasswordEncoder passwordEncoder) {
    	
        this.userRepository = userRepository;
        this.passwordEncoder=passwordEncoder;

    }

    @Override
    public UserResponse registerUser(UserRequest request) {
    	
        User user = UserMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        User savedUser = userRepository.save(user);
        return UserMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        return UserMapper.toResponse(user);
    }
    
    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

}
