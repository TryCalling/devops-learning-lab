package com.trycalling.devopslab;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HelloController {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${app.environment:local}")
    private String environment;

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Welcome to devops-learning-lab");
        response.put("status", "ok");
        response.put("timestamp", Instant.now().toString());
        return response;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("application", applicationName);
        response.put("environment", environment);
        response.put("timestamp", Instant.now().toString());
        response.put("purpose", "Spring Boot + Docker + CI/CD + Kubernetes learning lab");
        return response;
    }
}
