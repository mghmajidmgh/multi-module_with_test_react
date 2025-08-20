package com.example.app.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ForwardController {

    @GetMapping("/")
    public String forwardToIndex() {
        return "forward:/index.html";
    }
}
