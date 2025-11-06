package com.example.teste.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/testes")
public class TesteController {

    @GetMapping
    public ResponseEntity<String> teste() {
        return ResponseEntity
                .ok()
                .body("Testando essa Resposta e esse endpoint ne novo servido e nao e local.");
    }
}
