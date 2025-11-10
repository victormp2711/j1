package com.apacuana.j1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class J1Application {
    public static void main(String[] args) {
        SpringApplication.run(J1Application.class, args);
    }
}