package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public class LoanTypeController {
    @PostMapping
    public LoanTypeController createLoanTypeController(@RequestBody LoanTypeController user) {
        return user;
        }
        @GetMapping("/{id}")
        public LoanTypeController getLoanTypeControllerById(@PathVariable int id) {
            return new LoanTypeController();
            }
}
