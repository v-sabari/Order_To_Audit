package com.sabari.orderaudit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sabari.orderaudit.entity.AppUser;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}
