package com.clinic.userservice.controller;

import com.clinic.userservice.entity.User;
import com.clinic.userservice.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }
@GetMapping("/create")
public User create() {

    User user = new User();

    user.setUsername("Tom");
    user.setEmail("tom@gmail.com");
    user.setRole("PATIENT");
    user.setCreatedAt(LocalDateTime.now());

    return userRepository.save(user);
}
@GetMapping("/users/{id}")
public User getUserById(@PathVariable Long id) {

    return userRepository.findById(id)
            .orElse(null);
}
@GetMapping("/delete/{id}")
public String deleteUser(@PathVariable Long id) {

    userRepository.deleteById(id);

    return "User deleted!";
}
@PostMapping("/users")
public User createUser(@RequestBody User user) {

    user.setCreatedAt(LocalDateTime.now());

    return userRepository.save(user);
}
}