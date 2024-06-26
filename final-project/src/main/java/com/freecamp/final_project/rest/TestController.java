package com.freecamp.final_project.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/v1/test")
    public ResponseEntity<?> testResponse() {
        return ResponseEntity.ok("Hello on test configurations");
    }
}
