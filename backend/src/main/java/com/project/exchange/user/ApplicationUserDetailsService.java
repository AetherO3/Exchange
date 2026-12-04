package com.project.exchange.user;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.project.exchange.entities.Users;

@Service
@RequiredArgsConstructor
public class ApplicationUserDetailsService implements UserDetailsService{

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String userName)throws UsernameNotFoundException{
        Users user = userRepository.findByUserName(userName).orElseThrow(() -> new UsernameNotFoundException("Username " + userName + " not found."));

        return User.builder()
            .username(user.getUserName())
            .password(user.getPasswordHash())
            .roles("USER")
            .build();
    }
}
