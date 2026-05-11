package com.example.jpaexercise2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name can not be empty")
    @Size(min = 5, message = "name length should be more than 4 letters")
    @Column(columnDefinition = "varchar(15) not null")
    private String name;

    @NotEmpty(message = "username can not be empty")
    @Size(min = 5, message = "username length should be more than 4 letters")
    @Column(columnDefinition = "varchar(25) not null unique")
    private String username;

    @NotEmpty(message = "password can not be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotEmpty(message = "email can not be empty")
    @Email
    @Column(columnDefinition = "varchar(40) not null unique")
    private String email;

    @NotEmpty(message = "role can not be empty")
    @Pattern(regexp = "(?i)^(ADMIN)|(USER)$", message = "role should be either admin or user")
    @Column(columnDefinition = "varchar(5) not null")
    @Check(constraints = "role IN ('ADMIN', 'USER')")
    private String role;

    @NotNull
    @Positive
    @Column(columnDefinition = "int")
    private Integer age;
}
