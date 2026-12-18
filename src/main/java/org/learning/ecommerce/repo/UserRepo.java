package org.learning.ecommerce.repo;

import org.learning.ecommerce.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.ScopedValue;
import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {





    Optional<User> findByUserName(String username);

    Boolean existsByUserName(String username);

    Boolean existsByEmail(String email);
}
