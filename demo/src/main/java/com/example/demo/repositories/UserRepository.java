package com.example.demo.repositories;

import com.example.demo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Cette ligne magique permet à Spring de créer la requête SQL tout seul !
    Optional<User> findByUsername(String username);
}