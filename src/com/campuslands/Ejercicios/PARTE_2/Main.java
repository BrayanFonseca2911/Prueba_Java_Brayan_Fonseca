package com.campuslands.Ejercicios.PARTE_2;

import com.campuslands.Ejercicios.PARTE_2.exception.ProductoDuplicadoException;
import com.campuslands.Ejercicios.PARTE_2.model.Categoria;
import com.campuslands.Ejercicios.PARTE_2.model.Producto;
import com.campuslands.Ejercicios.PARTE_2.service.InventarioService;
import com.campuslands.Ejercicios.PARTE_2.service.VentaService;
import com.campuslands.Ejercicios.PARTE_2.ui.Menu;

public class Main {

    // Inicializa los servicios, carga los productos de prueba y arranca el menu
    public static void main(String[] args) {
        InventarioService inventarioService = new InventarioService();
        cargarDatosIniciales(inventarioService);


        VentaService ventaService = new VentaService(inventarioService);
        Menu menu = new Menu(inventarioService, ventaService);
        menu.iniciar();
    }

    // Registra los 5 productos iniciales con los que empieza la tienda
    private static void cargarDatosIniciales(InventarioService inventarioService) {
        try {
            inventarioService.agregarProducto(new Producto("P001", "Arroz 500 g", Categoria.ALIMENTOS, 3500, 20));
            inventarioService.agregarProducto(new Producto("P002", "Gaseosa 1,5 L", Categoria.BEBIDAS, 4200, 12));
            inventarioService.agregarProducto(new Producto("P003", "Cuaderno 100 hojas", Categoria.PAPELERIA, 5000, 3));
            inventarioService.agregarProducto(new Producto("P004", "Jabón en barra", Categoria.ASEO, 2800, 15));
            inventarioService.agregarProducto(new Producto("P005", "Leche 1 L", Categoria.ALIMENTOS, 4500, 2));
        } catch (ProductoDuplicadoException e) {
            System.out.println("Error al cargar datos iniciales: " + e.getMessage());
        }
    }
}
