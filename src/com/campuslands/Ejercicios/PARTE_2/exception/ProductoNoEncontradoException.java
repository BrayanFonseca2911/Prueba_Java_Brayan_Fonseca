package com.campuslands.Ejercicios.PARTE_2.exception;

// Excepcion para cuando se busca un codigo que no esta en el inventario
public class ProductoNoEncontradoException extends RuntimeException {
    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
