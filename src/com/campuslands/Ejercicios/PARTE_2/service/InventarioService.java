package com.campuslands.Ejercicios.PARTE_2.service;

import com.campuslands.Ejercicios.PARTE_2.exception.ProductoDuplicadoException;
import com.campuslands.Ejercicios.PARTE_2.exception.ProductoNoEncontradoException;
import com.campuslands.Ejercicios.PARTE_2.exception.StockInsuficienteException;
import com.campuslands.Ejercicios.PARTE_2.model.Categoria;
import com.campuslands.Ejercicios.PARTE_2.model.Producto;

import java.util.*;

public class InventarioService {

    private final Map<String, Producto> productos;

    public InventarioService() { this.productos = new LinkedHashMap<>(); }

    public void agregarProducto(Producto producto) throws ProductoDuplicadoException {
        if (producto == null) {
            throw new IllegalArgumentException("No se puede agregar un producto nulo");
        }
        String codigo = producto.getCodigo();
        if (productos.containsKey(codigo)) {
            throw new ProductoDuplicadoException("Ya existe un producto con el codigo: " + codigo);
        }
        productos.put(codigo, producto);
    }

    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException{
        if (codigo == null || codigo.isBlank()) {
            throw new ProductoNoEncontradoException("Debe ingresar un codigo VALIDO. ");
        }
        String clave = codigo.trim().toUpperCase();
        Producto producto = productos.get(clave);
        if (producto == null) {
            throw new ProductoNoEncontradoException("No se encontro ningun producto con el codigo: " + clave);

        }
        return producto;
    }

    public List<Producto> listarProductos() {return new ArrayList<>(productos.values());}

    public List<Producto> listarPorCategoria(Categoria categoria){
        List<Producto> resultado = new ArrayList<>();
        if (categoria == null) {
            return resultado;
        }
        for (Producto producto : productos.values()) {
            if (producto.getCategoria() == categoria) {
                resultado.add(producto);
            }
        }
        return resultado;
    }

    public void actualizarStock(String codigo, int cantidad) throws ProductoNoEncontradoException, StockInsuficienteException {
        Producto producto = buscarPorCodigo(codigo);
        int nuevoStock = producto.getStock() + cantidad;
        if (nuevoStock < 0) {
            throw new StockInsuficienteException("El stock no puede ser negativo. Stock actual de " + producto.getNombre() + ": " + producto.getStock());
        }
        producto.setStock(nuevoStock);
    }

    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        Producto producto = buscarPorCodigo(codigo);
        productos.remove(producto.getCodigo());
    }

    public List<Producto> productosConStockBajo(int minimo){
        if (minimo <= 0) {
            throw new IllegalArgumentException("El Stock minimo no debe ser menor a 0");
        }
        List<Producto> resultado = new ArrayList<>();
        for (Producto producto : productos.values()) {
            if (producto.getStock() < minimo) {
                resultado.add(producto);
            }
        }
        return resultado;
    }

    public double valorTotalInventario(){
        double total = 0;
        for (Producto producto : productos.values()) {
            total += producto.getPrecio() * producto.getStock();
        }
        return total;
    }

}
