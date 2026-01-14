package com.example.homework.repository;

import com.example.homework.domain.User;
import com.example.homework.filter.FilterableRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface UserRepository extends MongoRepository<User,String>, FilterableRepository<User> {

    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    List<User> filterByName(String name);
}
