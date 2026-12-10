package com.campuslands.Ejercicios.PARTE_2.exception;

public class ProductoDuplicadoException extends RuntimeException {
    public ProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
