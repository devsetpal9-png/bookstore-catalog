package com.devsetpal.bookstore.repository;

import com.devsetpal.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA automatically implements this query method
    Optional<User> findByUsername(String username);
}
