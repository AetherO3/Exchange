package com.project.exchange.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Users getUserData(@PathVariable Long id){
        return userService.getUserData(id);
    }

    @PostMapping("/register")
    public Users registerUser(@RequestBody RegisterUserDto dto){
        return userService.registerUser(dto.userName(), dto.password());
    }

}
