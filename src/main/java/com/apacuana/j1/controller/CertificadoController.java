package com.apacuana.j1.controller;

import com.apacuana.j1.model.CertificadoInfo;
import com.apacuana.j1.model.CertificadoResponse;
import com.apacuana.j1.service.CertificadoConsultaService;
import com.apacuana.j1.service.CertificadoRegisterService;
import com.apacuana.j1.service.CertificadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/certificado")
public class CertificadoController {

    @Autowired
    private CertificadoService certificadoService;

    @GetMapping("/generar")
    public Mono<CertificadoResponse> generarCertificado() {
        try {
            return Mono.just(certificadoService.generarCertificado());
        } catch (Exception e) {
            return Mono.error(new RuntimeException("Error generando certificado", e));
        }
    }

    @Autowired
    private CertificadoRegisterService certificadoRegisterService;

    @GetMapping("/generar-registrar")
    public Mono<String> generarYRegistrar() {
        return certificadoRegisterService.generarYRegistrar();
    }

    @Autowired
    private CertificadoConsultaService certificadoConsultaService;

    @GetMapping("/consultar")
    public Flux<CertificadoInfo> consultarCertificados() {
        return certificadoConsultaService.consultarCertificados();
    }


}
