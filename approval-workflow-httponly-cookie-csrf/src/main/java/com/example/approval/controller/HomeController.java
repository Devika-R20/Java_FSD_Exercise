package com.example.approval.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
            "success", true,
            "message", "Approval Workflow API is running",
            "docs", "/swagger-ui/index.html"
        );
    }
}