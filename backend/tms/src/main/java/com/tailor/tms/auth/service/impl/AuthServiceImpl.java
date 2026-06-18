package com.tailor.tms.auth.service.impl;

import com.tailor.tms.auth.dto.RegisterUserRequest;
import com.tailor.tms.auth.dto.UserResponse;
import com.tailor.tms.auth.entity.Role;
import com.tailor.tms.auth.entity.RoleName;
import com.tailor.tms.auth.entity.User;
import com.tailor.tms.auth.repository.RoleRepository;
import com.tailor.tms.auth.repository.UserRepository;
import com.tailor.tms.auth.service.AuthService;
import com.tailor.tms.common.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserResponse register(RegisterUserRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username already exists");
        }

        Role role = roleRepository
                .findByName(RoleName.valueOf(request.getRole().toUpperCase()))
                .orElseThrow(() ->
                        new BadRequestException("Role not found"));

        User user = User.builder()
                .fullName(request.getFullName())
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .active(true)
                .build();

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().getName().name())
                .build();
    }
}