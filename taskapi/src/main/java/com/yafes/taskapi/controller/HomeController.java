package com.yafes.taskapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")

public class HomeController {
@GetMapping("/home")
    public String home() {
        return "Hello Java!";
    }
    @GetMapping("/about")
    public String about() {
        return "My first Java REST API";
    }
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
        "success", true,
        "status", "online",
        "version", 0.1
        );
    }
}
