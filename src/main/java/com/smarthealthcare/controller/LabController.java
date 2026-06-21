package com.smarthealthcare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LabController {

    @GetMapping("/lab/tests")
    public String tests() {
        return "lab/tests";
    }

    @GetMapping("/lab/upload-report")
    public String uploadReport() {
        return "lab/upload-report";
    }
}