package com.smartgram.bhayale.repository;

import com.smartgram.bhayale.entity.Role;
import com.smartgram.bhayale.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByRole(Role role);
}
