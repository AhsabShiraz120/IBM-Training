package com.example.demo03_restapis;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/usersApi")
public class MyController{

    private List<String> users = List.of("Sujal", "Vaibhav", "Kom");

    @GetMapping
    public List<String> getUsers(){

        // this is returning JSON response
        return users;
    }
}

