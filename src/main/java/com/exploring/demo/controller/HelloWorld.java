package com.exploring.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping
    public ResponseEntity sayHello() {
        return new ResponseEntity("Hello World", HttpStatus.OK);
    }

    @GetMapping("/contact")
    public ResponseEntity sayContact() {
        return new ResponseEntity("Contact", HttpStatus.OK);
    }
}
