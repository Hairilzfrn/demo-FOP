package com.example.demo.functionSum;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class SumController {

    @GetMapping("/api/sum")
    public SumResponse sum(@RequestParam("a") double a, @RequestParam("b") double b) {
        return new SumResponse(a, b, a + b);
    }

    // Simple response record returned as JSON
    public record SumResponse(double a, double b, double result) {}
}
