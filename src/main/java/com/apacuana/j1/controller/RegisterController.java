package com.apacuana.j1.controller;

import com.apacuana.j1.model.RegisterRequest;
import com.apacuana.j1.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/register")
public class RegisterController {

    @Autowired
    private RegisterService registerService;

    @PostMapping
    public Mono<String> registrar(@RequestBody RegisterRequest request) {
        return registerService.registrarCertificado(request);
    }
}
