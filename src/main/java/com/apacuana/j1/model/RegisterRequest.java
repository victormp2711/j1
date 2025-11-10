package com.apacuana.j1.model;

import lombok.Data;

@Data
public class RegisterRequest {
    private String certificadoBase64;
    private String clavePrivadaBase64;
    private String password;
}
