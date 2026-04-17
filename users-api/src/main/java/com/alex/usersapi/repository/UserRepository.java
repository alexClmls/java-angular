package com.alex.usersapi.repository;

import com.alex.usersapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByPrenom(String prenom);

    // Utile pour vérifier un doublon avant création
    boolean existsByPrenom(String prenom);

    Optional<User> findByPrenomIgnoreCase(String prenom);
}