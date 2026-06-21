package com.smarthealthcare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DoctorController {

    @GetMapping("/doctor/appointments")
    public String appointments() {
        return "doctor/appointments";
    }

    @GetMapping("/doctor/prescriptions")
    public String prescriptions() {
        return "doctor/prescriptions";
    }
}