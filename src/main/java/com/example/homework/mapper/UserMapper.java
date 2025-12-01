package com.example.homework.mapper;

import com.example.homework.domain.User;
import com.example.homework.dto.UserCreate;
import com.example.homework.dto.UserResponse;
import com.example.homework.dto.UserUpdate;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toUserResponse(User user);
    User fromUserCreate(UserCreate userCreate);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUser(UserUpdate userUpdate, @MappingTarget User user);
}