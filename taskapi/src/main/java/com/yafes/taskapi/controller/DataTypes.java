package com.yafes.taskapi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping

public class DataTypes {
    @GetMapping("/types")
    public Map<String, Object> TypesMethod() {
        String username = "yafes";
        int age = 22;
        long id = 10000L;
        double price = 14999.99;
        float rate = 2.5F;
        boolean offline = false;
        char gender = 'M';
        var message = "Hello Java";
        return Map.of(
            "username", username,
            "age", age,
            "id", id,
            "price", price,
            "rate", rate,
            "offline", offline,
            "gender", gender,
            "message", message
        );
    }   
}
