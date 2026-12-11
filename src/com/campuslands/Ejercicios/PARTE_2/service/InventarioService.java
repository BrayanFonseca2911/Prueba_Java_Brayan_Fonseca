package com.campuslands.Ejercicios.PARTE_2.service;

import com.campuslands.Ejercicios.PARTE_2.exception.ProductoDuplicadoException;
import com.campuslands.Ejercicios.PARTE_2.exception.ProductoNoEncontradoException;
import com.campuslands.Ejercicios.PARTE_2.exception.StockInsuficienteException;
import com.campuslands.Ejercicios.PARTE_2.model.Categoria;
import com.campuslands.Ejercicios.PARTE_2.model.Producto;

import java.util.*;

public class InventarioService {

    private final Map<String, Producto> productos;

    // Se inicia el inventario usando LinkedHashMap para mantener el orden de registro
    public InventarioService() { this.productos = new LinkedHashMap<>(); }

    // Guarda primero un producto nuevo, pero verifica antes que el codigo no este repetido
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

    // Busca el producto por su codigo sin importar mayusculas o espacios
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

    // Devuelve una lista con todos los productos guardados
    public List<Producto> listarProductos() {return new ArrayList<>(productos.values());}

    // Filtra y devuelve solo los productos de la categoria elegida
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

    // Suma o resta unidades al stock verificando que nunca quede en negativo
    public void actualizarStock(String codigo, int cantidad) throws ProductoNoEncontradoException, StockInsuficienteException {
        Producto producto = buscarPorCodigo(codigo);
        int nuevoStock = producto.getStock() + cantidad;
        if (nuevoStock < 0) {
            throw new StockInsuficienteException("El stock no puede ser negativo. Stock actual de " + producto.getNombre() + ": " + producto.getStock());
        }
        producto.setStock(nuevoStock);
    }

    // Busca el producto por codigo y lo borra del inventario
    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        Producto producto = buscarPorCodigo(codigo);
        productos.remove(producto.getCodigo());
    }

    // Devuelve los productos que tienen menos unidades que el minimo indicado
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

    // Calcula cuanto vale todo el inventario multiplicando precio por stock
    public double valorTotalInventario(){
        double total = 0;
        for (Producto producto : productos.values()) {
            total += producto.getPrecio() * producto.getStock();
        }
        return total;
    }

}
