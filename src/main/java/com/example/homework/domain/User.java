package com.example.homework.domain;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String name;

    private String username;

    @Indexed(unique = true)
    private String email;

    private Boolean isDeleted;
}
