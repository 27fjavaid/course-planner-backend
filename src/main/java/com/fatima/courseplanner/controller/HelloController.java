package com.fatima.courseplanner.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //this class handles web requests
public class HelloController {

    @GetMapping("/hello") //runs hello() method
    public String hello(){
        return "My first Spring Boot API!";
    }
}
