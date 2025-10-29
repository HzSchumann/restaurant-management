package com.hz.restaurantmanagement.repository;

import com.hz.restaurantmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByLogin(String login);
    Optional<User> findByEmail(String email);
    List<User> findByNameContainingIgnoreCase(String name);
}
