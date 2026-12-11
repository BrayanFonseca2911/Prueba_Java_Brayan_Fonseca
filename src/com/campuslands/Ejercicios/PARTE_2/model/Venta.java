package com.campuslands.Ejercicios.PARTE_2.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Venta {

    private final int numero;
    private final LocalDateTime fecha;
    private final List<DetalleVenta> detalles;

    // En este metodo se Inicializa una venta validando su número, fecha y lista de detalles
    public Venta(int numero, LocalDateTime fecha, List<DetalleVenta> detalles) {
        if (numero <= 0){
            throw new IllegalArgumentException("El numero de venta debe ser mayor a 0");
        }
        if (fecha == null){
            throw new IllegalArgumentException("Fecha de venta NO debe ser nula");
        }
        if (detalles == null || detalles.isEmpty()){
            throw new IllegalArgumentException("La venta debe tener almenos un detalle");
        }
        this.numero = numero;
        this.fecha = fecha;
        this.detalles = new ArrayList<>(detalles);
    }

    public int getNumero() { return numero; }

    public LocalDateTime getFecha() { return fecha; }

    // Devuelve una copia de los detalles para proteger la lista original
    public List<DetalleVenta> getDetalles() { return new ArrayList<>(detalles); }

    // Suma los subtotales de todos los productos de la venta
    public double getTotal(){
        double total = 0;
        for (DetalleVenta detalle : detalles){
            total += detalle.getSubtotal();
        }
        return total;
    }

    // Arma el recibo completo de la venta con fecha, productos y total
    @Override
    public String toString(){
    DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    StringBuilder sb = new StringBuilder();
    sb.append("Venta #").append(numero)
       .append(" - Fecha: ").append(fecha.format(formatoFecha)).append('\n');
    for(DetalleVenta detalle : detalles){
        sb.append(detalle).append('\n');
    }
    sb.append(String.format(" %-25s %s", "TOTAL", Producto.LimpiarPrecio(getTotal())));
    return sb.toString();
    }
}
