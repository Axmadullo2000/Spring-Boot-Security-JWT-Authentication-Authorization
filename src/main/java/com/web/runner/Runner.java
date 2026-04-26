package com.web.runner;

import com.web.entity.Role;
import com.web.entity.User;
import com.web.entity.UserRole;
import com.web.repo.RoleRepository;
import com.web.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        Role userRole = roleRepository.findByRoles(UserRole.USER)
                .orElseGet(() -> roleRepository.save(new Role(UserRole.USER)));

        Role adminRole = roleRepository.save(new Role(UserRole.ADMIN));

        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User("admin", passwordEncoder.encode("admin"));
            admin.setRoles(new ArrayList<>(List.of(adminRole)));
            userRepository.save(admin);
        }

        if (userRepository.findByUsername("AxmadulloProgrammer").isEmpty()) {
            User user = new User("AxmadulloProgrammer", passwordEncoder.encode("12345678"));
            user.setRoles(new ArrayList<>(List.of(userRole)));
            userRepository.save(user);
        }
    }
}
