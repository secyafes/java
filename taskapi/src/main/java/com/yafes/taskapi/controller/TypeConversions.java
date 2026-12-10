package com.yafes.taskapi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping

public class TypeConversions {
    @GetMapping("/type-conversions")
    public Map<String, Object> TypeConversionsMethod() {
        String value = "125";
        int number = Integer.parseInt(value);
        long id = Long.parseLong(value);
        double price = Double.parseDouble("19.99");
        String text = String.valueOf(number);
        int result = (int) 19.99;
        return Map.of(
            "value", value,
            "number", number,
            "id", id,
            "price", price,
            "text", text,
            "result", result
        );
        /*
        {
        "text": "125",
        "price": 19.99,
        "number": 125,
        "id": 125,
        "result": 19,
        "value": "125"
        }
        */
    }
}
