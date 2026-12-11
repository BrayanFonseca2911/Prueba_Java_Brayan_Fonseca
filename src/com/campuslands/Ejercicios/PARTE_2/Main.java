package com.campuslands.Ejercicios.PARTE_2;

import com.campuslands.Ejercicios.PARTE_2.exception.ProductoDuplicadoException;
import com.campuslands.Ejercicios.PARTE_2.model.Categoria;
import com.campuslands.Ejercicios.PARTE_2.model.Producto;
import com.campuslands.Ejercicios.PARTE_2.service.InventarioService;
import com.campuslands.Ejercicios.PARTE_2.service.VentaService;
import com.campuslands.Ejercicios.PARTE_2.ui.Menu;

public class Main {

    public static void main(String[] args) {
        InventarioService inventarioService = new InventarioService();
        cargarDatosIniciales(inventarioService);


        VentaService ventaService = new VentaService(inventarioService);
        Menu menu = new Menu(inventarioService, ventaService);
        menu.iniciar();
    }

    private static void cargarDatosIniciales(InventarioService inventarioService) {
        try {
            inventarioService.agregarProducto(new Producto("P001", "Arroz 500 g", Categoria.Alimentos, 3500, 20));
            inventarioService.agregarProducto(new Producto("P002", "Gaseosa 1,5 L", Categoria.Bebidas, 4200, 12));
            inventarioService.agregarProducto(new Producto("P003", "Cuaderno 100 hojas", Categoria.Papeleria, 5000, 3));
            inventarioService.agregarProducto(new Producto("P004", "Jabón en barra", Categoria.Aseo, 2800, 15));
            inventarioService.agregarProducto(new Producto("P005", "Leche 1 L", Categoria.Alimentos, 4500, 2));
        } catch (ProductoDuplicadoException e) {
            System.out.println("Error al cargar datos iniciales: " + e.getMessage());
        }
    }
}
