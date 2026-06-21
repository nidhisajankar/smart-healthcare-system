package com.smarthealthcare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/admin/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/admin/manage-users")
    public String manageUsers() {
        return "admin/manage-users";
    }

    @GetMapping("/admin/system-data")
    public String systemData() {
        return "admin/system-data";
    }

}