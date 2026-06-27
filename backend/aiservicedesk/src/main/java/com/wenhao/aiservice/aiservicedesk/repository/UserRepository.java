package com.wenhao.aiservice.aiservicedesk.repository;

import com.wenhao.aiservice.aiservicedesk.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}
