package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MainController {

    @GetMapping("/")
    public Map<String, Object> greeting(@RequestParam(defaultValue = "World") String name) {

        Map<String, Object> greeting = new HashMap<>();
        greeting.put("message", "Route for return Hello World and the time");

        Map<String, Object> greetingRoute = new HashMap<>();
        greetingRoute.put("greeting", greeting);

        Map<String, Object> getRoutes = new HashMap<>();
        getRoutes.put("GET", greetingRoute);

        Map<String, Object> response = new HashMap<>();
        response.put("routes", getRoutes);

        return response;
    }
}

