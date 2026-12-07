package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.reto")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}