package com.campuslands.Ejercicios.PARTE_2.ui;

import com.campuslands.Ejercicios.PARTE_2.exception.ProductoDuplicadoException;
import com.campuslands.Ejercicios.PARTE_2.exception.ProductoNoEncontradoException;
import com.campuslands.Ejercicios.PARTE_2.exception.StockInsuficienteException;
import com.campuslands.Ejercicios.PARTE_2.model.Categoria;
import com.campuslands.Ejercicios.PARTE_2.model.DetalleVenta;
import com.campuslands.Ejercicios.PARTE_2.model.Producto;
import com.campuslands.Ejercicios.PARTE_2.model.Venta;
import com.campuslands.Ejercicios.PARTE_2.service.InventarioService;
import com.campuslands.Ejercicios.PARTE_2.service.VentaService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    private final InventarioService inventarioService;
    private final VentaService ventaService;
    private final Scanner scanner;

    // Recibe los servicios e inicializa el Scanner para leer datos por consola
    public Menu(InventarioService inventarioService, VentaService ventaService) {
        this.inventarioService = inventarioService;
        this.ventaService = ventaService;
        this.scanner = new Scanner(System.in);
    }

    // Mantiene el menu corriendo en bucle hasta que el usuario elija 0
    public void iniciar() {
        int opcion = -1;

        while (opcion != 0){
            mostrarOpciones();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion){
                case 1 -> registrarProducto();
                case 2 -> buscarProducto();
                case 3 -> listarProductos();
                case 4 -> listarPorCategoria();
                case 5 -> actualizarStock();
                case 6 -> eliminarProducto();
                case 7 -> productosConStockBajo();
                case 8 -> registarVenta();
                case 9 -> verVentasRealizadas();
                case 10 -> valorTotalInventario();
                case 0 -> System.out.println("Saliendo del Programa. ¡Hasta luego!");
                default -> System.out.println("Opcion no valida. Por favor intente de nuevo. ");
            }
            System.out.println();
        }
    }

    // Imprime en pantalla todas las opciones disponibles de la tienda
    private void mostrarOpciones(){
        System.out.println("============================");
        System.out.println("=   TIENDA EL INVENTARIO   =");
        System.out.println("============================");
        System.out.println(" 1. Registrar producto");
        System.out.println(" 2. Buscar producto por código");
        System.out.println(" 3. Listar productos");
        System.out.println(" 4. Listar productos por categoría");
        System.out.println(" 5. Actualizar stock");
        System.out.println(" 6. Eliminar producto");
        System.out.println(" 7. Productos con stock bajo");
        System.out.println(" 8. Registrar venta");
        System.out.println(" 9. Ver ventas realizadas");
        System.out.println("10. Valor total del inventario");
        System.out.println(" 0. Salir");
    }

    // Pide los datos por consola y registra un nuevo producto en el inventario
    private void registrarProducto(){
        System.out.println("============================");
        System.out.println("    REGISTRAR PRODUCTO      ");
        System.out.println("============================");
        String codigo = leerTexto("Codigo: ");
        String nombre = leerTexto("Nombre: ");
        Categoria categoria = seleccionarCategoria();
        if (categoria == null){
            return;
        }
        double precio = leerDouble("Precio: ");
        int stock = leerEntero("Stock inicial: ");

        try{
            Producto producto = new Producto(codigo, nombre, categoria, precio, stock);
            inventarioService.agregarProducto(producto);
            System.out.println("Producto registrado exitosamente.");
        } catch (ProductoDuplicadoException | IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }
    }
    // Pide un codigo y muestra la informacion del producto si existe
    private void buscarProducto(){
        System.out.println("============================");
        System.out.println("      BUSCAR PRODUCTO       ");
        System.out.println("============================");
        String codigo = leerTexto("Codigo del producto: ");
        try {
            Producto producto = inventarioService.buscarPorCodigo(codigo);
            System.out.println(producto);
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // Muestra en consola todos los productos registrados actualmente
    private void listarProductos(){
        System.out.println("============================");
        System.out.println("      LISTAR PRODUCTOS      ");
        System.out.println("============================");
        List<Producto> lista = inventarioService.listarProductos();
        if (lista.isEmpty()){
            System.out.println("No hay productos registrados");
            return;
        }
        for (Producto producto : lista){
            System.out.println(producto);
        }
    }
    // Pide elegir una categoria y lista solo los productos de esa categoria
    private void listarPorCategoria() {
        System.out.println("============================");
        System.out.println("    LISTAR POR CATEGORIA    ");
        System.out.println("============================");
        Categoria categoria = seleccionarCategoria();
        if (categoria == null){
            return;
        }
        List<Producto> lista = inventarioService.listarPorCategoria(categoria);
        if (lista.isEmpty()){
            System.out.println("No hay productos registrados");
            return;
        }
        for (Producto producto: lista){
            System.out.println(producto);
        }
    }
    // Permite sumar o descontar unidades al stock de un producto
    private void actualizarStock(){
        System.out.println("============================");
        System.out.println("      ACTUALIZAR STOCK      ");
        System.out.println("============================");
        String codigo = leerTexto("Codigo del producto: ");
        int cantidad = leerEntero("Cantidad a sumar (use numero negativo para restar): ");
        try{
            inventarioService.actualizarStock(codigo, cantidad);
            Producto actualizado = inventarioService.buscarPorCodigo(codigo);
            System.out.println("Stock actualizado. Nuevo estado: " + actualizado);
        } catch (ProductoNoEncontradoException | StockInsuficienteException e){
            System.out.println("Error: " +e.getMessage());
        }
    }

    // Pide el codigo de un producto para eliminarlo del inventario
    private void eliminarProducto(){
        System.out.println("============================");
        System.out.println("      ELIMINAR PRODUCTO     ");
        System.out.println("============================");
        String codigo = leerTexto("Codigo del producto a eliminar: ");
        try{
            inventarioService.eliminarProducto(codigo);
            System.out.println("Producto eliminado exitosamente.");
        } catch (ProductoNoEncontradoException e){
            System.out.println("Error: " +e.getMessage());
        }
    }

    // Pide un minimo y muestra los productos que tienen stock por debajo de ese valor
    private void productosConStockBajo(){
        System.out.println("============================");
        System.out.println("    PRODUCTOS STOCK BAJO    ");
        System.out.println("============================");
        int minimo = leerEntero("Ingrese el stock minimo: ");
        try{
            List<Producto> lista = inventarioService.productosConStockBajo(minimo);
            if (lista.isEmpty()){
                System.out.println("No hay productos con stock menor a " + minimo + ".");
                return;
            }
            for (Producto producto : lista){
                System.out.println(producto);
            }
        } catch (IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }
    }

    // Permite agregar varios productos hasta escribir FIN y procesa la venta
    private void registarVenta(){
        System.out.println("============================");
        System.out.println("       REGISTAR VENTA       ");
        System.out.println("============================");
        Map<String, Integer> items = new LinkedHashMap<>();

        while (true){
            String codigo = leerTexto("Codigo del producto (Escribe FIN para terminar: ");
            if (codigo == null || codigo.equalsIgnoreCase("FIN")){
                break;
            }

            try{
                inventarioService.buscarPorCodigo(codigo);
            } catch (ProductoNoEncontradoException e) {
                System.out.println("Error: " +e.getMessage());
                continue;
            }

            int cantidad = leerEntero("Cantidad: ");
            if (cantidad <= 0){
                System.out.println("Error: la cantidad debe ser mayor a 0");
                continue;
            }

            String clave = codigo.trim().toUpperCase();
            items.merge(clave, cantidad, Integer::sum);
        }

        if  (items.isEmpty()){
            System.out.println("VENTA CANCELADA -- PQ NO S AGREGARON PRODUCTOS");
            return;
        }

        try {
            Venta venta = ventaService.registrarVenta(items);
            System.out.println("\nVenta #" + venta.getNumero() + " registrada");
            for (DetalleVenta detalle : venta.getDetalles()){
                System.out.println(detalle);
            }
            System.out.printf(" %-25s %s%n", "TOTAL", Producto.LimpiarPrecio(venta.getTotal()));
        } catch (ProductoNoEncontradoException | StockInsuficienteException | IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }
    }

    // Muestra todas las facturas guardadas junto con el total acumulado vendido
    private void verVentasRealizadas(){
        System.out.println("============================");
        System.out.println("     VENTAS REALIZADAS      ");
        System.out.println("============================");
        List<Venta> ventas = ventaService.listarVentas();
        if (ventas.isEmpty()){
            System.out.println("Aun no se a registrado ventas");
            return;
        }
        for (Venta venta : ventas){
            System.out.println(venta);
            System.out.println("--------------------------");
        }
        System.out.println("Total vendido acumulado: " + Producto.LimpiarPrecio(ventaService.totalVendido()));
    }

    // Imprime el valor economico total de toda la mercancia actual
    private void valorTotalInventario(){
        double total = inventarioService.valorTotalInventario();
        System.out.println("\nValor total del inventario: " + Producto.LimpiarPrecio(total));
    }

    // Muestra las categorias numeradas para que el usuario seleccione una
    private Categoria seleccionarCategoria(){
        Categoria[] categorias = Categoria.values();
        System.out.println("Categorias disponibles: ");
        for (int i = 0; i<categorias.length; i++){
            System.out.println(" " + (i + 1) + ". " + categorias[i]);
        }
        int seleccion = leerEntero("Seleccione el numero de la categoria: ");
        if (seleccion < 1 || seleccion > categorias.length){
            System.out.println("Error: categoria no valida");
            return null;
        }
        return categorias[seleccion - 1];
    }

    // Lee una linea de texto quitando espacios sobrantes a los lados
    private String leerTexto(String mensaje){
        System.out.println(mensaje);
        if(!scanner.hasNextLine()){
            return null;
        }
        return scanner.nextLine().trim();
    }

    // Pide un numero entero y vuelve a preguntar si el usuario ingresa letras
    private int leerEntero(String mensaje){
        while (true){
            System.out.println(mensaje);
            if (!scanner.hasNextLine()){
                return 0;
            }
            String entrada = scanner.nextLine().trim();
            try{
                return Integer.parseInt(entrada);
            }catch (NumberFormatException e){
                System.out.println("Error: Entrada no valida. Porfavor solo ingrese un numero entero. ");
            }
        }
    }

    // Pide un numero decimal aceptando coma o punto sin que el programa se cierre
    private double leerDouble(String mensaje){
        while (true){
            System.out.println(mensaje);
            if (!scanner.hasNextLine()){
                return 0;
            }
            String entrada = scanner.nextLine().trim().replace(",",".");
            try{
                return Double.parseDouble(entrada);
            }catch (NumberFormatException e){
                System.out.println("Entrada invalida. Profavor ingrese un numero valido");
            }
        }
    }
}
