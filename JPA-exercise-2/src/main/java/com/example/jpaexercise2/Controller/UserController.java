package com.example.jpaexercise2.Controller;

import com.example.jpaexercise2.Api.ApiResponse;
import com.example.jpaexercise2.Model.User;
import com.example.jpaexercise2.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("user updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("user deleted"));
    }

    @GetMapping("/login/{username}/{password}")
    public ResponseEntity<?> login(@PathVariable String username, @PathVariable String password){

        return ResponseEntity.status(200).body(userService.login(username, password));
    }

    @GetMapping("/get-email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email){
        return ResponseEntity.status(200).body(userService.getByEmail(email));
    }
    @GetMapping("/get-role/{role}")
    public ResponseEntity<?> getByRole(@PathVariable String role){
        return ResponseEntity.status(200).body(userService.getByRole(role));
    }
    @GetMapping("/get-age/{min}")
    public ResponseEntity<?> getByAge(@PathVariable Integer min){
        return ResponseEntity.status(200).body(userService.getByAge(min));
    }



}
