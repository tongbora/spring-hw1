package com.example.homework.service;

import com.example.homework.dto.UserCreate;
import com.example.homework.dto.UserFilter;
import com.example.homework.dto.UserResponse;
import com.example.homework.dto.UserUpdate;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    UserResponse createUser(UserCreate userCreate);
    Page<UserResponse> getAllUser(int page, int size);
    Page<UserResponse> filter(UserFilter filter, int page, int size);
    UserResponse getUserById(String id);
    UserResponse updateUserById(String id, UserUpdate userUpdate);
    void deleteUserByID(String id);
}
