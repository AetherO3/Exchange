package com.project.exchange.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(String userName, String password){

        if(userRepository.existsByUserName(userName)){
            throw new IllegalArgumentException("Username" + userName + " already taken.");
        }
        
        String passwordHash = passwordEncoder.encode(password);

        User user = new User(userName, passwordHash);

        return userRepository.save(user);
    }
}
