package com.example.homework.service.impl;

import com.example.homework.domain.User;
import com.example.homework.dto.UserCreate;
import com.example.homework.dto.UserFilter;
import com.example.homework.dto.UserResponse;
import com.example.homework.dto.UserUpdate;
import com.example.homework.filter.FilteringFactory;
import com.example.homework.mapper.UserMapper;
import com.example.homework.repository.UserRepository;
import com.example.homework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserCreate userCreate) {
        User user = userMapper.fromUserCreate(userCreate);
        user.setIsDeleted(false);
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public Page<UserResponse> getAllUser(int page, int size) {
        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");

        Pageable pageable = PageRequest.of(page, size, sortByName);
        Page<User> users = userRepository.findAll(pageable);

        return users.map(userMapper::toUserResponse);
    }

    @Override
    public Page<UserResponse> filter(UserFilter filter, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> filteredCourses = userRepository.findAllWithFilter(User.class,
                FilteringFactory.parseFromParams(filter.filter(), User.class), pageable);
        return filteredCourses.map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse updateUserById(String id, UserUpdate userUpdate) {
        User user = userRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        userMapper.updateUser(userUpdate, user);
        userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public void deleteUserByID(String id) {
        userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        userRepository.deleteById(id);
    }
}
