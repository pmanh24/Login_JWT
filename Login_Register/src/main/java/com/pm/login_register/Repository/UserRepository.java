package com.pm.login_register.Repository;

import com.pm.login_register.entity.User;
import com.pm.login_register.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String input);

    boolean existsByUsername(String input);


}
