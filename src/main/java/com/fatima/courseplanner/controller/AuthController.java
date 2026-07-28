package com.fatima.courseplanner.controller;

import com.fatima.courseplanner.model.User;
import com.fatima.courseplanner.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import com.fatima.courseplanner.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/signup")
    public User signup(@RequestBody User user){

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){

        Optional<User> existingUser =
                userRepository.findByEmail(user.getEmail());

        if(existingUser.isPresent()){

            User foundUser = existingUser.get();

            if(passwordEncoder.matches(
                    user.getPassword(),
                    foundUser.getPassword()
            )){
                return jwtService.generateToken(foundUser.getEmail());
            }
        }

        return "Invalid email or password";
    }

}
