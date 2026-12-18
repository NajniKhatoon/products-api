package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/info") @Operation(summary = "Get a info message")
    public String info() {
        return "Products API: a Spring Boot REST API built for 5COSC019W Tutorial 1.";
    }
}