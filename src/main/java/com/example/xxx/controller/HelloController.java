package com.example.xxx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String hello() {
        return "等你很久了";
    }

    @GetMapping("/hi")
    public String hi(){
        return "hi";
    }
}
