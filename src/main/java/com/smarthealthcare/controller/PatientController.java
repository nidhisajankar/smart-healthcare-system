package com.smarthealthcare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientController {

    @GetMapping("/patient/book-test")
    public String bookTest() {
        return "patient/book-test";
    }

    @GetMapping("/patient/reports")
    public String reports() {
        return "patient/reports";
    }
}