package com.spring_security.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        // If you see this log, the request survived the whole filter chain
        System.out.println(">>> Controller reached");
        return "Hello from the controller";
    }

    @PostMapping("/transfer")
    public String transfer() {
        System.out.println(">>> Money transferred!");
        return "Transfer done";
    }

    @GetMapping("/api/payroll")
    public String payroll() {
        return "CEO: $500,000 | Erick: 3 cheesecakes";
    }

    @GetMapping("/api/payroll/2027")
    public String payroll2027() {
        return "Erick's raise: 1 extra cheesecake";
    }

    @GetMapping("/api/credit-cards")
    public String creditCards() {
        return "All our customers' credit cards";
    }
}