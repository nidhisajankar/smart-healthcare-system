package com.smarthealthcare.controller;

import com.smarthealthcare.entity.User;
import com.smarthealthcare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password) {

        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {

            if ("PATIENT".equals(user.getRole())) {
                return "patient/dashboard";
            }

            if ("DOCTOR".equals(user.getRole())) {
                return "doctor/dashboard";
            }

            if ("LAB".equals(user.getRole())) {
                return "lab/dashboard";
            }

            if ("ADMIN".equals(user.getRole())) {
                return "admin/dashboard";
            }
        }

        return "login";
    }
}