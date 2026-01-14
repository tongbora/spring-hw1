package com.example.homework;

import com.example.homework.domain.User;
import com.example.homework.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class HomeworkApplicationTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void contextLoads() {
        List<User> users = userRepository.filterByName("Kong Sisovandara");
        System.out.println("User: " + users);
        users.stream()
                .forEach(user -> System.out.println("Name: " +user.getName() + " Username: " + user.getUsername()));

    }

}
