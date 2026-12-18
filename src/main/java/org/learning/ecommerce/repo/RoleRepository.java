package org.learning.ecommerce.repo;

import org.learning.ecommerce.entities.AppRole;
import org.learning.ecommerce.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(AppRole appRole);
}
