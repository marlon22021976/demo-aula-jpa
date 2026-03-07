package com.example.demo.repositories;

import com.example.demo.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Como o seu username tem @Column(unique = true), 
    // este método será muito útil para buscar um usuário específico na hora do login
    Optional<User> findByUsername(String username);
    
}