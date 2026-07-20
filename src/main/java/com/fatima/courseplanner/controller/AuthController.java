package com.fatima.courseplanner.controller;
import com.fatima.courseplanner.model.User;
import com.fatima.courseplanner.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    public AuthController (UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        return userRepository.save(user);
    }
}
