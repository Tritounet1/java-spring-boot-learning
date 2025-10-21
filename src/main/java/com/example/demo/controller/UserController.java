package com.example.demo.controller;

import com.example.demo.exception.UserAlreadyExistsException;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new UserAlreadyExistsException("Email already in use");
        }

        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new UserAlreadyExistsException("Username already in use");
        }

        return userRepository.save(user);
    }

    @PutMapping
    public Object updateUser(@RequestBody User user) {
        Optional<User> newUser = userRepository.findById(user.getId());
        if (newUser.isPresent()) {
            throw new UserAlreadyExistsException("Email already in use");
        }
        newUser.ifPresent(user1 -> user1.setEmail(user.getEmail()));
        newUser.ifPresent(user1 -> user1.setUsername(user.getUsername()));
        newUser.ifPresent(user1 -> user1.setPassword(user.getPassword()));
        newUser.ifPresent(user1 -> userRepository.save(user1));
        return newUser;
    }

}