package com.project.exchange.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.project.exchange.entities.Users;

public interface UserRepository extends JpaRepository<Users, Long>{

    Optional<Users> findByUserName(String userName);
    boolean existsByUserName(String userName);
    
}
