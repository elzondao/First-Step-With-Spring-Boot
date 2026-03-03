package com.example.learningspring.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {

    @Operation(summary = "Endpoint de test", description = "Retourne un message simple pour valider l'API")
    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello Mugi from LearningSpring API");
    }

}
