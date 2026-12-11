package com.campuslands.Ejercicios.PARTE_2.model;

public class DetalleVenta {

    private final Producto producto;
    private final int cantidad;

    // Crea un detalle de venta validando el producto y la cantidad
    public DetalleVenta(Producto producto, int cantidad){
        if(producto == null){
            throw new IllegalArgumentException("Producto no puede ser nulo");
        }
        if(cantidad <= 0){
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto(){ return producto; }

    public int getCantidad(){ return cantidad; }

    // Multiplica el precio del producto por la cantidad llevada
    public double getSubtotal(){return producto.getPrecio() * cantidad; }

    // Formatea la linea del producto para mostrarla en la factura
    @Override
    public String toString(){
        return String.format(" %-20s x%-4d %s", producto.getNombre(), cantidad, Producto.LimpiarPrecio(getSubtotal()));
    }
}
