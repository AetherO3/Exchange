package com.project.exchange.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public UserResponseDto getUserData(@PathVariable Long id){
        return userService.getUserData(id);
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody RegisterUserDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(dto.userName(), dto.password()));
    }

    @PostMapping("/login")
    public UserResponseDto loginUser(@RequestBody UserLoginDto dto, HttpServletRequest req, HttpServletResponse res){
        return userService.loginUser(dto.userName(), dto.password(), req, res);
    }

}
