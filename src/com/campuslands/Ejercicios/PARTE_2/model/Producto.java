package com.campuslands.Ejercicios.PARTE_2.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Producto {

    private final String codigo;
    private String nombre;
    private Categoria categoria;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, Categoria categoria, double precio, int stock) {
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre nunca debe estar vacio");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("La categoria no puede ser nula");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock NO debe ser menor a 0");
        }

        this.codigo = codigo.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public String getCodigo() { return codigo; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre){
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre nunca debe estar vacio");
        }
        this.nombre = nombre.trim();
    }

    public Categoria getCategoria(){ return categoria; }

    public void setCategoria(Categoria categoria){
        if (categoria == null){
            throw new IllegalArgumentException("La categoria no puede ser nula");
        }
        this.categoria = categoria;
    }

    public double getPrecio() { return precio; }

    public void setPrecio(double precio){
        if (precio <= 0){
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        this.precio = precio;
    }

    public int getStock() { return stock; }

    public void setStock(int stock){
        if (stock < 0){
            throw new IllegalArgumentException("El stock NO debe ser menor a 0");
        }
        this.stock = stock;
    }

    public static String LimpiarPrecio(double valor){
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setDecimalSeparator('.');
        simbolos.setGroupingSeparator('.');
        DecimalFormat format = new DecimalFormat("#,##0.##", simbolos);
        return "$" + format.format(valor);
    }

    @Override
    public String toString(){
        return String.format("%s | %-20s | %-10s | %10s | Stock: %d", codigo, nombre, categoria, LimpiarPrecio(precio), stock);
    }
}

