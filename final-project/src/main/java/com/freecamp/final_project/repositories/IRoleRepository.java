package com.freecamp.final_project.repositories;

import com.freecamp.final_project.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IRoleRepository extends JpaRepository<Role, Integer> {
}
