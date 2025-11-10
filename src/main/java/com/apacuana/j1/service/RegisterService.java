package com.apacuana.j1.service;

import com.apacuana.j1.model.RegisterRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class RegisterService {

    private final WebClient webClient;

    public RegisterService(@Value("${apacuana.api.base-url}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Mono<String> registrarCertificado(RegisterRequest request) {
        return webClient.post()
                .uri("/register/certificado")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class);
    }
}
