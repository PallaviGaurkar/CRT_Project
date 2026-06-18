package com.tailor.tms.auth.config;

import com.tailor.tms.auth.entity.Role;
import com.tailor.tms.auth.entity.RoleName;
import com.tailor.tms.auth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        if (roleRepository.count() == 0) {

            for (RoleName roleName : RoleName.values()) {

                Role role = new Role();
                role.setName(roleName);

                roleRepository.save(role);
            }
        }
    }
}