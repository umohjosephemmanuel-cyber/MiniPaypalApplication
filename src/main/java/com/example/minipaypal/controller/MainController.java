package com.example.minipaypal.controller;

import com.example.minipaypal.model.User;
import com.example.minipaypal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    @Autowired
    private UserService service;

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {

        User user = service.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            model.addAttribute("user", user);
            return "dashboard";
        }

        return "login";
    }

    @PostMapping("/register")
    public String register(User user) {
        service.register(user);
        return "login";
    }
}