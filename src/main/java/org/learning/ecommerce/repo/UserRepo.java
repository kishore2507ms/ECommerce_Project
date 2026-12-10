package org.learning.ecommerce.repo;

import org.learning.ecommerce.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepo extends JpaRepository<User, Long> {


    List<User> id(Long id);
}
