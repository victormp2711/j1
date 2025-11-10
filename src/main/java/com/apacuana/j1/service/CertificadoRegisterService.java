package com.apacuana.j1.service;

import com.apacuana.j1.model.CertificadoResponse;
import com.apacuana.j1.model.RegisterRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Service
public class CertificadoRegisterService {

    private final CertificadoService certificadoService;
    private final WebClient webClient;

    public CertificadoRegisterService(CertificadoService certificadoService,
                                      @Value("${apacuana.api.base-url}") String baseUrl) {
        this.certificadoService = certificadoService;
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Mono<String> generarYRegistrar() {
        try {
            CertificadoResponse cert = certificadoService.generarCertificado();

            RegisterRequest request = new RegisterRequest();
            request.setCertificadoBase64(cert.getCertificadoBase64());
            request.setClavePrivadaBase64(cert.getClavePrivadaBase64());
            request.setPassword(""); // si no hay cifrado
            log.info("request : " + request);

            return webClient.post()
                    .uri("/register/certificado")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(String.class);
        } catch (Exception e) {
            return Mono.error(new RuntimeException("Error generando o registrando certificado", e));
        }
    }
}
