package com.freecamp.final_project.repositories;

import com.freecamp.final_project.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IUserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}
