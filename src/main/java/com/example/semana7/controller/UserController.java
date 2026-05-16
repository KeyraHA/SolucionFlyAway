package com.example.semana7.controller;


import com.example.semana7.dto.RequestUserDTO;
import com.example.semana7.dto.ResponseUserDTO;
import com.example.semana7.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    public UserController (UserService userService){
        this.userService = userService;
    }

    @PreAuthorize("permitAll()")
    @PostMapping
    public ResponseEntity<ResponseUserDTO> create(@Valid @RequestBody RequestUserDTO requestuserdto){
        ResponseUserDTO response = userService.create(requestuserdto);
        return ResponseEntity.ok(response);
    }
}
