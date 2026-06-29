package com.example.xxx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SbController {
    @GetMapping("/sb")
    public String sb() {
        return "sb";
    }
}
