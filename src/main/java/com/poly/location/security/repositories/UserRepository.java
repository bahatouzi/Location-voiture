package com.poly.location.security.repositories;

import com.poly.location.security.entities.AppRole;
import com.poly.location.security.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<AppUser, String> {
    AppUser findByUsername(String username);
}


