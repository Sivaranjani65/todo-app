package com.example.todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    /*@Autowired
    private UserRepository userRepository;

    // Get all users
    @GetMapping
    public List<user_table> getAllUsers() {
        return userRepository.findAll();
    }

    // Add a new user
    @PostMapping
    public user_table createUser(@RequestBody user_table user) {
        return userRepository.save(user);
    }*/
}
