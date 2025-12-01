package com.example.homework.controller;


import com.example.homework.dto.UserCreate;
import com.example.homework.dto.UserResponse;
import com.example.homework.dto.UserUpdate;
import com.example.homework.repository.UserRepository;
import com.example.homework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping()
    public List<UserResponse> getAllUsers(){
       return userService.getAllUser();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id){
        return userService.getUserById(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@RequestBody UserCreate userCreate){
        return userService.createUser(userCreate);
    }

    @PutMapping("/{id}")
    public UserResponse updateUserById(@PathVariable String id,@RequestBody UserUpdate userUpdate){
        return userService.updateUserById(id, userUpdate);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable String id){
        userService.deleteUserByID(id);
    }
}
