package com.admin.login_service.repository;

import com.admin.login_service.entity.User;  // ✅ corrected
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
