package org.aurora.repository;

import org.aurora.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByEmailIgnoreCase(String email);
}
