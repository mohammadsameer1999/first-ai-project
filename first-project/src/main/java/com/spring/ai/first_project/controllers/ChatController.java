package com.spring.ai.first_project.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ChatController {
    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String g) {
          return  ResponseEntity.ok("This is working fine....!");
    }
@GetMapping("hello")
public String message(String message) {
System.out.println("Hello Vishal and Shariq ji");
return "hello Shariq";
}
}

