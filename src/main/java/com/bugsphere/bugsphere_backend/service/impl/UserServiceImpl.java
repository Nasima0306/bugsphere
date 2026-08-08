package com.bugsphere.bugsphere_backend.service.impl;

import com.bugsphere.bugsphere_backend.dto.CreateUserRequest;
import com.bugsphere.bugsphere_backend.dto.UserResponse;
import com.bugsphere.bugsphere_backend.entity.User;
import com.bugsphere.bugsphere_backend.exception.ResourceNotFoundException;
import com.bugsphere.bugsphere_backend.mapper.UserMapper;
import com.bugsphere.bugsphere_backend.repository.UserRepository;
import com.bugsphere.bugsphere_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .role(request.getRole())
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserMapper.toResponse(user);
    }
}