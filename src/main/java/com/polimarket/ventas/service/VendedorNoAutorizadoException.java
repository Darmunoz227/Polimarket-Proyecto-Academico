package com.polimarket.ventas.service;

public class VendedorNoAutorizadoException extends RuntimeException {

    public VendedorNoAutorizadoException(String message) {
        super(message);
    }
}
