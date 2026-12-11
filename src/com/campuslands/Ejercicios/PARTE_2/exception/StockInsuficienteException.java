package com.campuslands.Ejercicios.PARTE_2.exception;

// Excepcion para cuando no alcanzan las unidades disponibles en stock
public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
