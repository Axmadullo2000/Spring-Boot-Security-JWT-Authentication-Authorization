package com.web.service;


import com.web.dto.AuthRequest;
import com.web.entity.Role;
import com.web.entity.User;
import com.web.entity.UserRole;
import com.web.repo.RoleRepository;
import com.web.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void register(AuthRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username is already in use");
        }

        Role userRole = roleRepository.findByRoles(UserRole.USER)
                .orElseGet(() -> roleRepository.save(new Role(UserRole.USER)));

        User user = new User(
            request.getUsername(),
            passwordEncoder.encode(request.getPassword())
        );
        user.setRoles(new ArrayList<>(List.of(userRole)));


        userRepository.save(user);
    }

}
