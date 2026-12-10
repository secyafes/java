package com.yafes.taskapi.controller;

import java.util.Map;
import java.util.Objects;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/v2")

public class HomeController2 {
    @GetMapping("/home")
    public String HomeMethod() {
        return "Hello Home Page!";
    }
    @GetMapping("/about")
    public String AboutMethod() {
        return "Hello About Page!";
    }
    @GetMapping("/health") 
    public Map<String, Object> HealthMethod() {
        return Map.of(
            "success", true,
            "status", "online",
            "version", 0.2
        );
    }
}
