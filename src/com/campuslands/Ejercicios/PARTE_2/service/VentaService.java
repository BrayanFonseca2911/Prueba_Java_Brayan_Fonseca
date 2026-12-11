package com.campuslands.Ejercicios.PARTE_2.service;

import com.campuslands.Ejercicios.PARTE_2.exception.ProductoNoEncontradoException;
import com.campuslands.Ejercicios.PARTE_2.exception.StockInsuficienteException;
import com.campuslands.Ejercicios.PARTE_2.model.DetalleVenta;
import com.campuslands.Ejercicios.PARTE_2.model.Producto;
import com.campuslands.Ejercicios.PARTE_2.model.Venta;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VentaService {
    private final InventarioService inventarioService;
    private final List<Venta> ventas;
    private int consecutivo;

    // Conecta con el inventario e inicia la lista de ventas y el consecutivo en 1
    public VentaService(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
        this.ventas = new ArrayList<>();
        this.consecutivo = 1;
    }

    // Valida el stock de todos los items y si todo esta bien descuenta y guarda la venta
    public Venta registrarVenta(Map<String, Integer> items) throws ProductoNoEncontradoException, StockInsuficienteException {

        if(items == null || items.isEmpty()){
            throw new IllegalArgumentException("La Venta deberia tener almenos un producto");
        }

        // Primero validamos todos los productos y su stock sin descontar nd
        List<DetalleVenta> detalles = new ArrayList<>();
        for(Map.Entry<String, Integer> entry : items.entrySet()){
            String codigo = entry.getKey();
            Integer cantidad = entry.getValue();

            if (cantidad == null || cantidad <= 0){
                throw new IllegalArgumentException("La cantidad para el producto " + codigo +  "debe ser mayor que 0");
            }
            Producto producto = inventarioService.buscarPorCodigo(codigo);
            if (producto.getStock() < cantidad) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para " + producto.getNombre()
                                + " (disponible: " + producto.getStock()
                                + ", solicitado: " + cantidad + "). No se realizó la venta.");
            }

            detalles.add(new DetalleVenta(producto, cantidad));
        }

        // Si todas las validaciones pasaron, descontamos el stock
        for (DetalleVenta detalle : detalles) {
            inventarioService.actualizarStock(detalle.getProducto().getCodigo(), -detalle.getCantidad());
        }

        Venta venta = new Venta(consecutivo, LocalDateTime.now(), detalles);
        consecutivo++;
        ventas.add(venta);
        return venta;
    }

    // Devuelve el historial de todas las ventas registradas
    public List<Venta> listarVentas() {
        return new ArrayList<>(ventas);
    }

    // Suma el dinero total de todas las ventas hechas hasta el momento
    public double totalVendido() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.getTotal();
        }
        return total;
    }
}
