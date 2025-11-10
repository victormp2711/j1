package com.apacuana.j1.model;

import lombok.Data;

@Data
public class CertificadoInfo {
    private String sujeto;
    private String emisor;
    private String serial;
    private String fechaInicio;
    private String fechaFin;
}
