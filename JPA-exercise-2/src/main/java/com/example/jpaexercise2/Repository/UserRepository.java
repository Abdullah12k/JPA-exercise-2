package com.example.jpaexercise2.Repository;

import com.example.jpaexercise2.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    @Query("select u from User u where u.id = ?1")
    User findUserById(Integer id);

    @Query("select u from User u where u.email = ?1")
    User findUserByEmail(String email);

    @Query("select u from User u where u.role = ?1")
    List<User> findUserByRole(String role);

    @Query("select u from User u where u.age >= ?1")
    List<User> findUserByAgeOrAbove(Integer min);

    @Query("select u from User u where u.username = ?1 and u.password = ?2")
    User findUserByUsernameAndPassword(String username, String password);

}
