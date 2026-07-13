package com.cognizant.loanservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    @GetMapping("/loans")
    public String getLoan() {
        return "Welcome to Loan Microservice";
    }
}