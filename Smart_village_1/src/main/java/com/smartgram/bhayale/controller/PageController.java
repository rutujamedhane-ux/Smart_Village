package com.smartgram.bhayale.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping("/about")
    public String about() {
        return "forward:/about.html";
    }

    @GetMapping("/schemes")
    public String schemes() {
        return "forward:/schemes.html";
    }

    @GetMapping("/complaints")
    public String complaints() {
        return "forward:/complaints.html";
    }

    @GetMapping("/notices")
    public String notices() {
        return "forward:/notices.html";
    }

    @GetMapping("/events")
    public String events() {
        return "forward:/events.html";
    }

    @GetMapping("/projects")
    public String projects() {
        return "forward:/projects.html";
    }

    @GetMapping("/citizens")
    public String citizens() {
        return "forward:/citizens.html";
    }

    @GetMapping("/contact")
    public String contact() {
        return "forward:/contact.html";
    }

    @GetMapping("/login")
    public String login() {
        return "forward:/login.html";
    }

    @GetMapping("/register")
    public String register() {
        return "forward:/register.html";
    }
}