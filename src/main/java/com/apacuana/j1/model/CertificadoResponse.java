package com.apacuana.j1.model;

import lombok.Data;

@Data
public class CertificadoResponse {
    private String certificadoBase64;
    private String clavePrivadaBase64;
}
