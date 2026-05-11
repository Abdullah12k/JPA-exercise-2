package com.example.jpaexercise2.Service;

import com.example.jpaexercise2.Api.ApiException;
import com.example.jpaexercise2.Model.User;
import com.example.jpaexercise2.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user){
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null){
            throw new  ApiException("user not found");
        }
        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id){
        User delete = userRepository.findUserById(id);
        if (delete == null){
            throw new ApiException("user not found");
        }
        userRepository.delete(delete);
    }

    public User login(String username, String password){
        if (userRepository.findUserByUsernameAndPassword(username,password) == null){
            throw new ApiException("username or password is wrong");
        }
        return userRepository.findUserByUsernameAndPassword(username, password);
    }

    public User getByEmail(String email){
        if (userRepository.findUserByEmail(email) == null){
            throw new ApiException("email not found");
        }
        return userRepository.findUserByEmail(email);
    }

    public List<User> getByRole(String role){
        return userRepository.findUserByRole(role);
    }

    public List<User> getByAge(Integer min){
        return userRepository.findUserByAgeOrAbove(min);
    }

}
