package com.apacuana.j1.service;

import com.apacuana.j1.model.CertificadoInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Service
public class CertificadoConsultaService {

    private final WebClient webClient;

    public CertificadoConsultaService(@Value("${apacuana.api.base-url}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Flux<CertificadoInfo> consultarCertificados() {
        return webClient.get()
                .uri("/register/certificado")
                .retrieve()
                .bodyToFlux(CertificadoInfo.class);
    }
}
