package com.project.exchange.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Users getUserData(Long id){
        Users user = userRepository.findById(id)
            .orElseThrow(()->new RuntimeException("User not found"));

        return user;
    }

    public Users registerUser(String userName, String password){

        if(userRepository.existsByUserName(userName)){
            System.out.println("Username already taken.");
        }

        return userRepository.save(Users.builder()
                .userName(userName)
                .passwordHash(passwordEncoder.encode(password))
                .build());
    }
}
