package com.project.exchange.user;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import com.project.exchange.entities.Users;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();

    // TODO: Find user by username(Which user is gonna know their userId).
    // TODO: The user can get only their data, whereas the admin can get any user's data.
    public UserResponseDto getUserData(Long id){
        Users user = userRepository.findById(id)
            .orElseThrow(()->new RuntimeException("User not found"));

        return new UserResponseDto(user.getUserName(), user.getId());
    }

    public UserResponseDto registerUser(String userName, String password){

        if(userRepository.existsByUserName(userName)){
            System.out.println("Username already taken.");
        }

        Users user = userRepository.save(Users.builder()
                .userName(userName)
                .passwordHash(passwordEncoder.encode(password))
                .build());

        return new UserResponseDto(userName, user.getId());
    }

    public UserResponseDto loginUser(String userName, String password, HttpServletRequest req, HttpServletResponse res){

        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, password));

        SecurityContext context = SecurityContextHolder.createEmptyContext();

        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, req, res);

        Users user = userRepository.findByUserName(auth.getName()).orElseThrow();

        return new UserResponseDto(userName, user.getId());
    }
}
