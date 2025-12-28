package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class LoanController {
    @PostMapping
public LoanController createLoanController(@RequestBody LoanController user) {
    return user;
}
@GetMapping("/{id}")
public LoanController getLoanControllerById(@PathVariable int id) {
    return new LoanController();
}
}
