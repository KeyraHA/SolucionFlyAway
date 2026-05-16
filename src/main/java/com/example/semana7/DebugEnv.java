package com.example.semana7;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DebugEnv {

    @Value("${spring.datasource.url}")
    private String url;

    @PostConstruct
    public void print() {
        System.out.println("DB URL FINAL: " + url);
    }
}