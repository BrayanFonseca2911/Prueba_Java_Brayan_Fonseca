package com.campuslands.Ejercicios.PARTE_1;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1 {
    // 1. Estadísticas de un arreglo
    //Reciba un arreglo de enteros y muestre el mayor, el menor, el promedio (con dos decimales) y cuántos
    //números son pares. En este ejercicio no use streams ni Arrays.sort.

    // En este metodo, está recorriendo el arreglo para hallar el mayor, el menor, el promedio y contar los pares
    public static void EstadisticasArreglo(int[] numeros) {
        if (numeros == null || numeros.length == 0){
            System.out.println("No existe el arreglo. ");
            return;
        }

        int mayor = numeros[0];
        int menor = numeros[0];
        int suma = 0;
        int pares = 0;

        for (int actual : numeros) {
            if(actual > mayor){
                mayor = actual;
            }
            if(actual < menor){
                menor = actual;
            }
            suma += actual;
            if (actual % 2 == 0) {
                pares ++;
            }
        }
        double promedio = (double) suma / numeros.length;
        System.out.printf(Locale.US,"Mayor: %d | Menor: %d | Promedio: %.2f | Pares: %d%n", mayor, menor, promedio, pares );
    }
    // Pide la cantidad al usuario y los numeros por medio de la consola para probar el metodo
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Dime ¿Cuantos numeros desea calcular? ");
        int cantidad = scanner.nextInt();

        int[] UsuarioNumeros = new int[cantidad];
        for  (int i = 0; i < cantidad; i++) {
            System.out.println("Ingresa el numero " + (i + 1) + ": ");
            UsuarioNumeros[i] = scanner.nextInt();
        }
            EstadisticasArreglo(UsuarioNumeros);
        scanner.close();
    }
}
