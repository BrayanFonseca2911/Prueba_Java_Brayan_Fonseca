package com.campuslands.Ejercicios.PARTE_2.exception;

// Excepcion para cuando se intenta registrar un codigo que ya existe
public class ProductoDuplicadoException extends RuntimeException {
    public ProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
