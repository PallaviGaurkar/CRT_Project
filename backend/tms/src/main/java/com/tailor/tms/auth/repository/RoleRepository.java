package com.tailor.tms.auth.repository;

import com.tailor.tms.auth.entity.Role;
import com.tailor.tms.auth.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository
        extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}